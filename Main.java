import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

class Equipe
{

    public int id;
    public int TP;
    public int FA;
    public int acertos;

    public Equipe(int id, int TP, int FA, int acertos)
    {
        this.id = id;
        this.TP = TP;
        this.FA = FA;
        this.acertos = acertos;
    }

    @Override
    public String toString() 
    {
        return "Equipe " + this.id + " (TP=" + this.TP + ", FA=" + this.FA + ", acertos=" + this.acertos + ") Penal= " + (TP + (FA * 20));
    }
}

public class Main 
{
    public static void main(String[] args) 
    {
        try (Scanner input = new Scanner(System.in)) 
        {
            int numEquipes;
            int numProblemas;
            // Leitura de Dados
            while (true)
            {
                HashMap<Integer, List<Equipe>> equipes = new HashMap<>();
                String[] aux;
                aux = input.nextLine().split(" ");
                numEquipes = Integer.parseInt(aux[0]);
                numProblemas = Integer.parseInt(aux[1]);

                if (numProblemas == 0 && numEquipes == 0) break;
                for(int i = 0; i < numEquipes; i++)
                {
                    int acertos, TP, FA;
                    acertos = 0;
                    TP = 0;
                    FA = 0;
                    aux = input.nextLine().split(" ");
                    for (int j = 0; j < numProblemas; j++) 
                    {
                        int tentativas, tempo;
                        String[] aux2 = aux[j].split("/");
                        tentativas = Integer.parseInt(aux2[0]);
                        if(!aux2[1].equals("-"))
                        {
                            tempo = Integer.parseInt(aux2[1]);
                            FA += (tentativas-1);
                            TP += tempo;
                            acertos++;
                        }
                    }
                    // Criar Equipe
                    Equipe equipe = new Equipe(i, TP, FA, acertos);
                    addEquipe(equipes, equipe);
                }

                // Ordena por penalidade: 
                for (var entry : equipes.entrySet()) 
                {
                    entry.getValue().sort(Comparator.comparingInt(e -> e.TP + (e.FA * 20)));
                }

                double limiteInferior = 1;
                double limiteSuperior = Double.POSITIVE_INFINITY;

                for (var entry : equipes.entrySet()) 
                {
                    List<Equipe> lista = entry.getValue();
                    for (int n = 0; n < lista.size() - 1; n++) 
                    {
                        Equipe i = lista.get(n);
                        Equipe j = lista.get(n + 1);
                        
                        // Retas paralelas, nao ha solucao
                        if (i.FA == j.FA) continue;

                        double denominador = i.FA - j.FA;
                        double numerador = j.TP - i.TP;
                        
                        double EP = numerador / denominador;

                        if (EP > 20)
                        {
                            if (numerador % denominador == 0) EP--;
                            limiteSuperior = Math.min(limiteSuperior, EP);
                        }
                        else if(EP < 20)
                        {
                            limiteInferior = Math.max(limiteInferior, EP + 1);
                        }
                        else
                        {
                            limiteInferior = 20;
                            limiteSuperior = 20;
                        }
                    }
                }

                // Solucao final: 
                if(Double.isInfinite(limiteSuperior))
                {
                    System.out.println((int)Math.floor(limiteInferior) + " *");
                }
                else
                {
                    System.out.println((int)Math.floor(limiteInferior) + " " + (int)Math.floor(limiteSuperior));
                }
            }
        }
    }
    
    static void addEquipe(HashMap<Integer, List<Equipe>> mapa, Equipe e) 
    {
        mapa.computeIfAbsent(e.acertos, k -> new ArrayList<>()).add(e);
    }
}
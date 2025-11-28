import java.util.Deque;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Random;
import java.util.Set;

public class SistemaImpressao {

    private final Deque<Documento> filaImpressao;
    private final Set<Integer> idsUsados;
    private final Random random;

    public SistemaImpressao() {
        this.filaImpressao = new LinkedList<>();
        this.idsUsados = new HashSet<>();
        this.random = new Random();
    }

    private int gerarIdUnico() {
        int novoId;
        do {
            novoId = random.nextInt(1000) + 1; 
        } while (idsUsados.contains(novoId));
        idsUsados.add(novoId);
        return novoId;
    }

    private Documento criarNovoDocumento() {
        int idUnico = gerarIdUnico();
        return new Documento(idUnico);
    }

    public void adicionar_documento_normal() {
        Documento doc = criarNovoDocumento();
        filaImpressao.addLast(doc); 
        System.out.println("✅ Normal adicionado ao FINAL: " + doc);
    }

    public void adicionar_documento_urgente() {
        Documento doc = criarNovoDocumento();
        filaImpressao.addFirst(doc); 
        System.out.println("🔥 Urgente adicionado ao INÍCIO: " + doc);
    }

    public Documento processar_proximo() {
        Documento doc = filaImpressao.pollFirst();
        if (doc != null) {
            System.out.println("➡️ Processado (INÍCIO): " + doc);
        } else {
            System.out.println("⚠️ Fila vazia! Nada para processar.");
        }
        return doc;
    }

    public Documento processar_ultimo() {
        Documento doc = filaImpressao.pollLast();
        if (doc != null) {
            System.out.println("⬅️ Processado (FINAL): " + doc);
        } else {
            System.out.println("⚠️ Fila vazia! Nada para processar.");
        }
        return doc;
    }

    public void visualizar_fila() {
        System.out.println("\n--- 📄 FILA DE IMPRESSÃO (" + total_documentos() + " docs) ---");
        if (filaImpressao.isEmpty()) {
            System.out.println("      (A fila está vazia)");
        } else {
            filaImpressao.forEach(doc -> System.out.println("    " + doc));
        }
        System.out.println("----------------------------------------\n");
    }

    public boolean fila_vazia() {
        return filaImpressao.isEmpty();
    }

    public int total_documentos() {
        return filaImpressao.size();
    }

    public int total_paginas() {
        return filaImpressao.stream()
                            .mapToInt(Documento::getPaginas)
                            .sum();
    }

    public static void main(String[] args) {
        SistemaImpressao sistema = new SistemaImpressao();
        
        System.out.println("--- INICIANDO TESTE DO SISTEMA DE IMPRESSÃO ---");
        
        sistema.adicionar_documento_normal();
        sistema.adicionar_documento_normal();
        
        sistema.adicionar_documento_urgente(); 
        sistema.adicionar_documento_urgente();
        
        sistema.visualizar_fila();
        
        System.out.println("🔢 Total de Documentos na Fila: " + sistema.total_documentos());
        System.out.println("📜 Total de Páginas para Imprimir: " + sistema.total_paginas());
        System.out.println("❓ A fila está vazia? " + sistema.fila_vazia());

        System.out.println("\n--- PROCESSAMENTO E REMOÇÃO ---");

        sistema.processar_proximo(); 
        sistema.processar_ultimo();
        
        sistema.visualizar_fila();
        
        System.out.println("--- PROCESSANDO O RESTANTE PELO INÍCIO ---");
        while (!sistema.fila_vazia()) {
            sistema.processar_proximo();
        }

        sistema.visualizar_fila();
        System.out.println("❓ A fila está vazia após o processamento? " + sistema.fila_vazia());
    }
}
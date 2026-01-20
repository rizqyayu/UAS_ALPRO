package org.example;
import java.util.*;

class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

class BinarySearchTree {
    Node root;

    void insert(int data) {
        root = insertRec(root, data);
    }

    Node insertRec(Node root, int data) {
        if (root == null) {
            return new Node(data);
        }
        if (data < root.data) {
            root.left = insertRec(root.left, data);
        } else if (data > root.data) {
            root.right = insertRec(root.right, data);
        }
        return root;
    }

    boolean search(int data) {
        return searchRec(root, data);
    }

    boolean searchRec(Node root, int data) {
        if (root == null) return false;
        if (root.data == data) return true;
        if (data < root.data) {
            return searchRec(root.left, data);
        } else {
            return searchRec(root.right, data);
        }
    }
}

class HuffmanNode {
    char ch;
    int freq;
    HuffmanNode left, right;

    HuffmanNode(char ch, int freq) {
        this.ch = ch;
        this.freq = freq;
    }
}

class HuffmanCoding {

    static void buildHuffmanTree(String text) {
        Map<Character, Integer> freqMap = new HashMap<>();

        for (char c : text.toCharArray()) {
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
        }

        PriorityQueue<HuffmanNode> pq =
                new PriorityQueue<>(Comparator.comparingInt(a -> a.freq));

        for (Map.Entry<Character, Integer> entry : freqMap.entrySet()) {
            pq.add(new HuffmanNode(entry.getKey(), entry.getValue()));
        }

        while (pq.size() > 1) {
            HuffmanNode left = pq.poll();
            HuffmanNode right = pq.poll();

            HuffmanNode parent = new HuffmanNode('-', left.freq + right.freq);
            parent.left = left;
            parent.right = right;

            pq.add(parent);
        }

        HuffmanNode root = pq.poll();

        System.out.println("\nKode Huffman:");
        printCode(root, "");
    }

    static void printCode(HuffmanNode node, String code) {
        if (node == null) return;

        if (node.ch != '-') {
            System.out.println(node.ch + " : " + code);
        }

        printCode(node.left, code + "0");
        printCode(node.right, code + "1");
    }
}

public class BST_Huffman {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        BinarySearchTree bst = new BinarySearchTree();
        int pilihan;

        do {
            System.out.println("\n=== MENU UTAMA ===");
            System.out.println("1. Binary Search Tree");
            System.out.println("2. Huffman Coding");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine();

            if (pilihan == 1) {
                bstMenu(input, bst);
            } else if (pilihan == 2) {
                System.out.print("Masukkan teks: ");
                String text = input.nextLine();
                HuffmanCoding.buildHuffmanTree(text);
            } else if (pilihan == 3) {
                System.out.println("Program selesai.");
            } else {
                System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 3);

        input.close();
    }

    static void bstMenu(Scanner input, BinarySearchTree bst) {
        int pilih;
        do {
            System.out.println("\n--- MENU BST ---");
            System.out.println("1. Tambah Data");
            System.out.println("2. Cari Data");
            System.out.println("3. Kembali");
            System.out.print("Pilih: ");
            pilih = input.nextInt();

            if (pilih == 1) {
                System.out.print("Masukkan angka: ");
                bst.insert(input.nextInt());
            } else if (pilih == 2) {
                System.out.print("Masukkan angka yang dicari: ");
                int cari = input.nextInt();
                if (bst.search(cari)) {
                    System.out.println("Data ditemukan.");
                } else {
                    System.out.println("Data tidak ditemukan.");
                }
            }
        } while (pilih != 3);
    }
}

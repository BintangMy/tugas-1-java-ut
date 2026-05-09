// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
import java.util.Scanner;

public class Main {
   public Main() {
   }

   public static void main(String[] var0) {
      Menu[] var1 = new Menu[]{new Menu("Nasi Padang", (double)25000.0F, "Makanan"), new Menu("Nasi Goreng", (double)20000.0F, "Makanan"), new Menu("Mie Ayam", (double)15000.0F, "Makanan"), new Menu("Sate Ayam", (double)30000.0F, "Makanan"), new Menu("Es Teh", (double)5000.0F, "Minuman"), new Menu("Es Jeruk", (double)7000.0F, "Minuman"), new Menu("Kopi", (double)10000.0F, "Minuman"), new Menu("Jus Alpukat", (double)15000.0F, "Minuman")};
      tampilkanMenu(var1);
      Scanner var2 = new Scanner(System.in);
      System.out.println("\nMasukkan pesanan Anda (Maksimal 4 menu).");
      System.out.println("Format: Nama Menu = Jumlah (contoh: Nasi Padang = 2)");
      System.out.println("Kosongkan (tekan Enter) jika tidak ada pesanan lagi.\n");
      Menu var3 = null;
      int var4 = 0;
      Menu var5 = null;
      int var6 = 0;
      Menu var7 = null;
      int var8 = 0;
      Menu var9 = null;
      int var10 = 0;
      System.out.print("Pesanan 1: ");
      String var11 = var2.nextLine();
      if (!var11.isEmpty() && var11.contains("=")) {
         String[] var12 = var11.split("=");
         var3 = cariMenu(var1, var12[0].trim());
         if (var3 != null) {
            var4 = Integer.parseInt(var12[1].trim());
         } else {
            System.out.println("Menu tidak ditemukan!");
         }
      }

      if (!var11.isEmpty()) {
         System.out.print("Pesanan 2: ");
         String var16 = var2.nextLine();
         if (!var16.isEmpty() && var16.contains("=")) {
            String[] var13 = var16.split("=");
            var5 = cariMenu(var1, var13[0].trim());
            if (var5 != null) {
               var6 = Integer.parseInt(var13[1].trim());
            } else {
               System.out.println("Menu tidak ditemukan!");
            }
         }

         if (!var16.isEmpty()) {
            System.out.print("Pesanan 3: ");
            String var17 = var2.nextLine();
            if (!var17.isEmpty() && var17.contains("=")) {
               String[] var14 = var17.split("=");
               var7 = cariMenu(var1, var14[0].trim());
               if (var7 != null) {
                  var8 = Integer.parseInt(var14[1].trim());
               } else {
                  System.out.println("Menu tidak ditemukan!");
               }
            }

            if (!var17.isEmpty()) {
               System.out.print("Pesanan 4: ");
               String var18 = var2.nextLine();
               if (!var18.isEmpty() && var18.contains("=")) {
                  String[] var15 = var18.split("=");
                  var9 = cariMenu(var1, var15[0].trim());
                  if (var9 != null) {
                     var10 = Integer.parseInt(var15[1].trim());
                  } else {
                     System.out.println("Menu tidak ditemukan!");
                  }
               }
            }
         }
      }

      cetakStruk(var3, var4, var5, var6, var7, var8, var9, var10);
      var2.close();
   }

   static void tampilkanMenu(Menu[] var0) {
      System.out.println("=== DAFTAR MENU RESTORAN ===");
      System.out.println("--- Kategori: Makanan ---");
      System.out.println("- " + var0[0].nama + " (Rp" + var0[0].harga + ")");
      System.out.println("- " + var0[1].nama + " (Rp" + var0[1].harga + ")");
      System.out.println("- " + var0[2].nama + " (Rp" + var0[2].harga + ")");
      System.out.println("- " + var0[3].nama + " (Rp" + var0[3].harga + ")");
      System.out.println("\n--- Kategori: Minuman ---");
      System.out.println("- " + var0[4].nama + " (Rp" + var0[4].harga + ")");
      System.out.println("- " + var0[5].nama + " (Rp" + var0[5].harga + ")");
      System.out.println("- " + var0[6].nama + " (Rp" + var0[6].harga + ")");
      System.out.println("- " + var0[7].nama + " (Rp" + var0[7].harga + ")");
   }

   static Menu cariMenu(Menu[] var0, String var1) {
      switch (var1.toLowerCase()) {
         case "nasi padang" -> {
            return var0[0];
         }
         case "nasi goreng" -> {
            return var0[1];
         }
         case "mie ayam" -> {
            return var0[2];
         }
         case "sate ayam" -> {
            return var0[3];
         }
         case "es teh" -> {
            return var0[4];
         }
         case "es jeruk" -> {
            return var0[5];
         }
         case "kopi" -> {
            return var0[6];
         }
         case "jus alpukat" -> {
            return var0[7];
         }
         default -> {
            return null;
         }
      }
   }

   static void cetakStruk(Menu var0, int var1, Menu var2, int var3, Menu var4, int var5, Menu var6, int var7) {
      System.out.println("\n========================================");
      System.out.println("             STRUK PESANAN              ");
      System.out.println("========================================");
      double var8 = (double)0.0F;
      if (var0 != null && var1 > 0) {
         double var10 = var0.harga * (double)var1;
         var8 += var10;
         System.out.println(var0.nama + "\n  " + var1 + " x Rp" + var0.harga + " = Rp" + var10);
      }

      if (var2 != null && var3 > 0) {
         double var21 = var2.harga * (double)var3;
         var8 += var21;
         System.out.println(var2.nama + "\n  " + var3 + " x Rp" + var2.harga + " = Rp" + var21);
      }

      if (var4 != null && var5 > 0) {
         double var22 = var4.harga * (double)var5;
         var8 += var22;
         System.out.println(var4.nama + "\n  " + var5 + " x Rp" + var4.harga + " = Rp" + var22);
      }

      if (var6 != null && var7 > 0) {
         double var23 = var6.harga * (double)var7;
         var8 += var23;
         System.out.println(var6.nama + "\n  " + var7 + " x Rp" + var6.harga + " = Rp" + var23);
      }

      if (var8 == (double)0.0F) {
         System.out.println("Tidak ada pesanan valid.");
         System.out.println("========================================");
      } else {
         System.out.println("----------------------------------------");
         System.out.println("Total Harga Menu     : Rp" + var8);
         double var24 = var8 * 0.1;
         double var12 = (double)20000.0F;
         double var14 = var8 + var24 + var12;
         System.out.println("Pajak (10%)          : Rp" + var24);
         System.out.println("Biaya Pelayanan      : Rp" + var12);
         System.out.println("----------------------------------------");
         System.out.println("Total Biaya          : Rp" + var14);
         double var16 = (double)0.0F;
         String var18 = "";
         if (var14 > (double)100000.0F) {
            var16 = var14 * 0.1;
            var18 = "Diskon 10% (Total Biaya > Rp100.000)";
         } else if (var14 > (double)50000.0F) {
            if (var0 != null && var0.kategori.equals("Minuman")) {
               if (var1 >= 2) {
                  var16 = var0.harga;
                  var18 = "Beli 1 Gratis 1 (" + var0.nama + ")";
               } else {
                  var18 = "Beli 1 Gratis 1! (Anda berhak mendapat tambahan 1 " + var0.nama + " Gratis)";
               }
            } else if (var2 != null && var2.kategori.equals("Minuman")) {
               if (var3 >= 2) {
                  var16 = var2.harga;
                  var18 = "Beli 1 Gratis 1 (" + var2.nama + ")";
               } else {
                  var18 = "Beli 1 Gratis 1! (Anda berhak mendapat tambahan 1 " + var2.nama + " Gratis)";
               }
            } else if (var4 != null && var4.kategori.equals("Minuman")) {
               if (var5 >= 2) {
                  var16 = var4.harga;
                  var18 = "Beli 1 Gratis 1 (" + var4.nama + ")";
               } else {
                  var18 = "Beli 1 Gratis 1! (Anda berhak mendapat tambahan 1 " + var4.nama + " Gratis)";
               }
            } else if (var6 != null && var6.kategori.equals("Minuman")) {
               if (var7 >= 2) {
                  var16 = var6.harga;
                  var18 = "Beli 1 Gratis 1 (" + var6.nama + ")";
               } else {
                  var18 = "Beli 1 Gratis 1! (Anda berhak mendapat tambahan 1 " + var6.nama + " Gratis)";
               }
            }
         }

         if (var16 > (double)0.0F) {
            System.out.println("\n--- PENAWARAN KHUSUS ---");
            System.out.println(var18);
            System.out.println("Potongan Harga       : -Rp" + var16);
         } else if (!var18.isEmpty()) {
            System.out.println("\n--- PENAWARAN KHUSUS ---");
            System.out.println(var18);
         }

         double var19 = var14 - var16;
         System.out.println("========================================");
         System.out.println("TOTAL PEMBAYARAN     : Rp" + var19);
         System.out.println("========================================");
      }
   }
}

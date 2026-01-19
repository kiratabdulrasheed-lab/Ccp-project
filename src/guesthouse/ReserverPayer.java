// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package guesthouse;

import java.util.HashMap;

public class ReserverPayer {
   private String name;
   private HashMap<Integer, Reservation> reservations = new HashMap();

   public ReserverPayer(String var1) {
      this.name = var1;
   }

   public void addReservation(Reservation var1) {
      this.reservations.put(var1.getReservationNumber(), var1);
   }

   public Reservation removeReservation(int var1) {
      return (Reservation)this.reservations.remove(var1);
   }

   public boolean hasReservation(int var1) {
      return this.reservations.containsKey(var1);
   }

   public String getName() {
      return this.name;
   }
}

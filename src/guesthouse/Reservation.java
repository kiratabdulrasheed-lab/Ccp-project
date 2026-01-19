// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package guesthouse;

public class Reservation {
   private int reservationNumber;
   private ReserverPayer reserverPayer;
   private Room room;

   public Reservation(int var1, ReserverPayer var2, Room var3) {
      this.reservationNumber = var1;
      this.reserverPayer = var2;
      this.room = var3;
   }

   public int getReservationNumber() {
      return this.reservationNumber;
   }

   public ReserverPayer getReserverPayer() {
      return this.reserverPayer;
   }

   public Room getRoom() {
      return this.room;
   }

   public String toString() {
      return "Reservation#" + this.reservationNumber;
   }
}

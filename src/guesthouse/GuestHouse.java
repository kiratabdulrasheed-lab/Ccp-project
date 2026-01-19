
package guesthouse;

import java.util.HashMap;

public class GuestHouse {
   private HashMap<Integer, Reservation> reservations = new HashMap();

   public GuestHouse() {
   }

   public void addReservation(Reservation var1) {
      this.reservations.put(var1.getReservationNumber(), var1);
   }

   public String cancelReservation(int var1) {
      Reservation var2 = (Reservation)this.reservations.get(var1);
      if (var2 == null) {
         return "Reservation not found: " + var1;
      } else {
         this.reservations.remove(var1);
         ReserverPayer var3 = var2.getReserverPayer();
         if (var3 != null) {
            var3.removeReservation(var1);
         }

         Room var4 = var2.getRoom();
         if (var4 != null) {
            var4.deallocateRoom(var2);
         }

         return "Reservation " + var1 + " cancelled successfully.";
      }
   }
}

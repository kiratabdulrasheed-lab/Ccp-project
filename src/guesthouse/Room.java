
package guesthouse;

import java.util.ArrayList;
import java.util.List;

public class Room {
   private int roomNumber;
   private List<Reservation> roomReservations = new ArrayList();

   public Room(int var1) {
      this.roomNumber = var1;
   }

   public void allocateRoom(Reservation var1) {
      this.roomReservations.add(var1);
   }

   public void deallocateRoom(Reservation var1) {
      this.roomReservations.remove(var1);
   }

   public int getRoomNumber() {
      return this.roomNumber;
   }
}

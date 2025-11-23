class wonders {
    void location() {
        System.out.println("location is:");
    }

    class GreatWall extends wonders {
        void location() {
            System.out.println("Great Wall is in China");
        }
    }

    class Petra extends wonders {
        void location() {
            System.out.println("Petra is in Jordan");
        }
    }

    class Colosseum extends wonders {
        void location() {
            System.out.println("Colosseum is in Italy");
        }
    }

    class Christ extends wonders {
        void location() {
            System.out.println("Christ the Redeemer is in Brazil");
        }
    }

    class MachuPicchu extends wonders {
        void location() {
            System.out.println("Machu Picchu is in Peru");
        }
    }

    class TajMahal extends wonders {
        void location() {
            System.out.println("Taj Mahal is in India");
        }
    }

    class ChichenItza extends wonders {
        void location() {
            System.out.println("Chichen Itza is in Mexico");
        }
    }

    public static class Main {
        public static void main(String[] args) {
            wonders W = new wonders();
            wonders.GreatWall GW = new wonders().new GreatWall();
            wonders.Petra P = new wonders().new Petra();
            wonders.Colosseum C = new wonders().new Colosseum();
            wonders.Christ Ch = new wonders().new Christ();
            wonders.MachuPicchu MP = new wonders().new MachuPicchu();
            wonders.TajMahal TM = new wonders().new TajMahal();
            wonders.ChichenItza CI = new wonders().new ChichenItza();

            W.location();
            GW.location();
            P.location();
            C.location();
            Ch.location();
            MP.location();
            TM.location();
            CI.location();
        }
    }
}
class Main{
    public static void main(String[] args)
    {
        Player1 seeta=new Player1("seeta","sword",100);
        System.out.println(seeta);

        seeta.damageByGun1();
        seeta.damageByGun2();
        //seeta.damageByGun2();

        seeta.heal();
        System.out.println("health : "+seeta.getHealth());

        System.out.println("------------------------------------------------");

        Player2  geeta=new Player2("geeta","sword",20,true,90);
        System.out.println(geeta); 

        geeta.damageByGun1();
        geeta.damageByGun2();
        geeta.damageByGun2();

        geeta.heal();
        System.out.println("health : "+geeta.getHealth());

        
        

    }
}
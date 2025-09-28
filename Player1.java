class Player1
{
   private  String name;
   private String weapon;
   private int health;

   Player1(String name,String weapon,int health)
   {
     this.name=name;
     this.weapon=weapon;
     if(health<0 || health>100)
     {
        this.health=100;
     }
     else{
        this.health=health;
     }
   }

   public String getName()
   {
    return name;
   }
   public String getWeapon()
   {
    return weapon;
   }
   public int getHealth()
   {
    return health;
   }

   public String toString()
   {
    return "name :"+name+"  |   weapon : "+weapon+"   |   health : "+health+"\n";
   }

   public void damageByGun1()
   {
       this.health-=30;
       System.out.println(this.name+"  hit by gun 1 health is : "+this.health);
       System.out.println();
       if(this.health<=0)
       {
          this.health=0;
       }
       if(this.health==0)
       {
         System.out.println(this.name+" is dead...");
       }

   }

   public void damageByGun2()
   {
       this.health-=40;
       System.out.println(this.name+"  hit by gun 2  and health is : "+this.health);
       
       if(this.health<=0)
       {
          this.health=0;
       }

       

       if(this.health==0)
       {
         System.out.println(this.name+" is dead...");
       }

   }

   public void heal()
   {
    if(this.health<=0)
    {
        System.out.println(this.name+"  is dead . Not possible to heal");
    }
    else{
          System.out.println("this.health  in heal  : "+this.health);
    this.health=100;
    System.out.println(this.name+" is healing...");
   }



}

}
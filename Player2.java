class Player2  extends Player1{
    private boolean isArmed;
    private int health;

    Player2(String name,String weapon,int health,boolean b,int health2)
    {
        super(name,weapon,health);
        this.isArmed=b;
        if(health2<=0 || health2>100)
        {
            this.health=100;
        }
        else{
            this.health=health2;
        }
    }
    public String getName()
   {
    return super.getName();
   }
   public String getWeapon()
   {
    return super.getWeapon();
   }
   public int getHealth()
   {
    return health;
   }

    public String toString()
   {
    return " name :"+this.getName()+"   |   weapon : "+this.getWeapon()+"    |    health : "+this.health+"   |     isArmed : "+isArmed+"\n";
   }

   public void damageByGun1()
   {
       if(isArmed)
       {
        
         this.health-=20;
       }
       else{
        this.health-=30;
       }
       
       
       System.out.println(this.getName()+"  hit by gun 1  and health is : "+this.health);
       
       if(this.health<=0)
       {
          this.health=0;
       }
       if(this.health==0)
       {
         System.out.println(this.getName()+" is dead...");
       }

   }

   public void damageByGun2()
   {
        if(isArmed)
       {
         this.health-=30;
       }
       else{
        this.health-=40;
       }
       System.out.println(this.getName()+"  hit by gun 2  and health is : "+this.health);
       
       if(this.health<=0)
       {
          this.health=0;
       }
       if(this.health==0)
       {
         System.out.println(this.getName()+" is dead...");
       }

   }

   public void heal()
   {
      if(this.health<=0)
    {
        System.out.println(this.getName()+"  is dead . Not possible to heal");
    }
    else{
          
    this.health=100;
    System.out.println(this.getName()+" is healing...");
   }


}
}
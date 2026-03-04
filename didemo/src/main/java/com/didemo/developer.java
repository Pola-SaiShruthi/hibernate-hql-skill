
package com.didemo;

public class developer {
  
  private laptop lap;

  public laptop getLap() {
    return lap;
  }

  public void setLap(laptop lap) {
    this.lap = lap;
  }
  

  public developer(laptop lap) {
    super();
    this.lap = lap;
  }

  public void build() {
    System.out.println("we are developing an awsome application");
    lap.compile();
    
  }
}



package com.singleton_vs_prototype;

import org.springframework.stereotype.Service;

@Service
public class BeanService {

  private final SingletonBean singletonBean1;
  private final SingletonBean singletonBean2;

  private final PrototypeBean prototypeBean1;
  private final PrototypeBean prototypeBean2;

  public BeanService(SingletonBean singletonBean1, SingletonBean singletonBean2, PrototypeBean prototypeBean1, PrototypeBean prototypeBean2) {
    this.singletonBean1 = singletonBean1;
    this.singletonBean2 = singletonBean2;
    this.prototypeBean1 = prototypeBean1;
    this.prototypeBean2 = prototypeBean2;
  }


}

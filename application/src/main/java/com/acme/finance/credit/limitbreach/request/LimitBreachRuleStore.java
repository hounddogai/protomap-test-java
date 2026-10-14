package com.acme.finance.credit.limitbreach.request;

import java.util.List;
import java.util.Optional;

/** Keeps limit breach rules by code. */
public interface LimitBreachRuleStore {
    Optional<LimitBreachRule> find(String code);

    void save(LimitBreachRule item);

    boolean remove(String code);

    List<LimitBreachRule> list();
}

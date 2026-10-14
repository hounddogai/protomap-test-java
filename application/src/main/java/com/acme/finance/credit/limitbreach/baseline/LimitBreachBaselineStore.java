package com.acme.finance.credit.limitbreach.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps limit breach baselines by code. */
public interface LimitBreachBaselineStore {
    Optional<LimitBreachBaseline> find(String code);

    void save(LimitBreachBaseline item);

    boolean remove(String code);

    List<LimitBreachBaseline> list();
}

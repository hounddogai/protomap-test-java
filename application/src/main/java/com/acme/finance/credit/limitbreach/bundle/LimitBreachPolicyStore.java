package com.acme.finance.credit.limitbreach.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps limit breach policies by code. */
public interface LimitBreachPolicyStore {
    Optional<LimitBreachPolicy> find(String code);

    void save(LimitBreachPolicy item);

    boolean remove(String code);

    List<LimitBreachPolicy> list();
}

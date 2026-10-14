package com.acme.finance.credit.limitbreach.group;

import java.util.List;
import java.util.Optional;

/** Keeps limit breach groups by code. */
public interface LimitBreachGroupStore {
    Optional<LimitBreachGroup> find(String code);

    void save(LimitBreachGroup item);

    boolean remove(String code);

    List<LimitBreachGroup> list();
}

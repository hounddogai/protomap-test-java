package com.acme.finance.credit.limitbreach.metric;

import java.util.List;
import java.util.Optional;

/** Keeps manual limit breach groups by code. */
public interface ManualLimitBreachGroupStore {
    Optional<ManualLimitBreachGroup> find(String code);

    void save(ManualLimitBreachGroup item);

    boolean remove(String code);

    List<ManualLimitBreachGroup> list();
}

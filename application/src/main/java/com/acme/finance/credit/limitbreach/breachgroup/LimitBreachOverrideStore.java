package com.acme.finance.credit.limitbreach.breachgroup;

import java.util.List;
import java.util.Optional;

/** Keeps limit breach overrides by code. */
public interface LimitBreachOverrideStore {
    Optional<LimitBreachOverride> find(String code);

    void save(LimitBreachOverride item);

    boolean remove(String code);

    List<LimitBreachOverride> list();
}

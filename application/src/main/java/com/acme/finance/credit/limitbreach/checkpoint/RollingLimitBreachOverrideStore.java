package com.acme.finance.credit.limitbreach.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps rolling limit breach overrides by code. */
public interface RollingLimitBreachOverrideStore {
    Optional<RollingLimitBreachOverride> find(String code);

    void save(RollingLimitBreachOverride item);

    boolean remove(String code);

    List<RollingLimitBreachOverride> list();
}

package com.acme.finance.cashmgmt.sweep.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps sweep rules by code. */
public interface SweepRuleStore {
    Optional<SweepRule> find(String code);

    void save(SweepRule item);

    boolean remove(String code);

    List<SweepRule> list();
}

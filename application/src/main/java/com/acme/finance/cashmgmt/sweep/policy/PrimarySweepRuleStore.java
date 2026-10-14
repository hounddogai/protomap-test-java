package com.acme.finance.cashmgmt.sweep.policy;

import java.util.List;
import java.util.Optional;

/** Keeps primary sweep rules by code. */
public interface PrimarySweepRuleStore {
    Optional<PrimarySweepRule> find(String code);

    void save(PrimarySweepRule item);

    boolean remove(String code);

    List<PrimarySweepRule> list();
}

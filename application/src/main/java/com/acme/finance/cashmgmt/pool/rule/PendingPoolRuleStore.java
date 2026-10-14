package com.acme.finance.cashmgmt.pool.rule;

import java.util.List;
import java.util.Optional;

/** Keeps pending pool rules by code. */
public interface PendingPoolRuleStore {
    Optional<PendingPoolRule> find(String code);

    void save(PendingPoolRule item);

    boolean remove(String code);

    List<PendingPoolRule> list();
}

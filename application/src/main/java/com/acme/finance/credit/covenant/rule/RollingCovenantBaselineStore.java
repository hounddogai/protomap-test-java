package com.acme.finance.credit.covenant.rule;

import java.util.List;
import java.util.Optional;

/** Keeps rolling covenant baselines by code. */
public interface RollingCovenantBaselineStore {
    Optional<RollingCovenantBaseline> find(String code);

    void save(RollingCovenantBaseline item);

    boolean remove(String code);

    List<RollingCovenantBaseline> list();
}

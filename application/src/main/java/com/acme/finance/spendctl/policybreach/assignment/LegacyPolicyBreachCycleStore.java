package com.acme.finance.spendctl.policybreach.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps legacy policy breach cycles by code. */
public interface LegacyPolicyBreachCycleStore {
    Optional<LegacyPolicyBreachCycle> find(String code);

    void save(LegacyPolicyBreachCycle item);

    boolean remove(String code);

    List<LegacyPolicyBreachCycle> list();
}

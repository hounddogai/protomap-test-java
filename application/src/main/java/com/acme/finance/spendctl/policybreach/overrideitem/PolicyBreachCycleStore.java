package com.acme.finance.spendctl.policybreach.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps policy breach cycles by code. */
public interface PolicyBreachCycleStore {
    Optional<PolicyBreachCycle> find(String code);

    void save(PolicyBreachCycle item);

    boolean remove(String code);

    List<PolicyBreachCycle> list();
}

package com.acme.finance.closeops.periodclose.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps lenient period close rules by code. */
public interface LenientPeriodCloseRuleStore {
    Optional<LenientPeriodCloseRule> find(String code);

    void save(LenientPeriodCloseRule item);

    boolean remove(String code);

    List<LenientPeriodCloseRule> list();
}

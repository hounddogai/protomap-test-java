package com.acme.finance.closeops.periodclose.rule;

import java.util.List;
import java.util.Optional;

/** Keeps period close rules by code. */
public interface PeriodCloseRuleStore {
    Optional<PeriodCloseRule> find(String code);

    void save(PeriodCloseRule item);

    boolean remove(String code);

    List<PeriodCloseRule> list();
}

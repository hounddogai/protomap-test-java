package com.acme.finance.closeops.periodclose.closerule;

import java.util.List;
import java.util.Optional;

/** Keeps capped period close rules by code. */
public interface CappedPeriodCloseRuleStore {
    Optional<CappedPeriodCloseRule> find(String code);

    void save(CappedPeriodCloseRule item);

    boolean remove(String code);

    List<CappedPeriodCloseRule> list();
}

package com.acme.finance.taxops.filing.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled filing rules by code. */
public interface ScheduledFilingRuleStore {
    Optional<ScheduledFilingRule> find(String code);

    void save(ScheduledFilingRule item);

    boolean remove(String code);

    List<ScheduledFilingRule> list();
}

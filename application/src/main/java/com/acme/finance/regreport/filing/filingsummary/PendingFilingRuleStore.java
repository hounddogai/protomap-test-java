package com.acme.finance.regreport.filing.filingsummary;

import java.util.List;
import java.util.Optional;

/** Keeps pending filing rules by code. */
public interface PendingFilingRuleStore {
    Optional<PendingFilingRule> find(String code);

    void save(PendingFilingRule item);

    boolean remove(String code);

    List<PendingFilingRule> list();
}

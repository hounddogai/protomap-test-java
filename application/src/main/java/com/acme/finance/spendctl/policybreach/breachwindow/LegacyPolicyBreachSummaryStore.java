package com.acme.finance.spendctl.policybreach.breachwindow;

import java.util.List;
import java.util.Optional;

/** Keeps legacy policy breach summaries by code. */
public interface LegacyPolicyBreachSummaryStore {
    Optional<LegacyPolicyBreachSummary> find(String code);

    void save(LegacyPolicyBreachSummary item);

    boolean remove(String code);

    List<LegacyPolicyBreachSummary> list();
}

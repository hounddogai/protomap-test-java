package com.acme.finance.closeops.reconciliation.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps global reconciliation summaries by code. */
public interface GlobalReconciliationSummaryStore {
    Optional<GlobalReconciliationSummary> find(String code);

    void save(GlobalReconciliationSummary item);

    boolean remove(String code);

    List<GlobalReconciliationSummary> list();
}

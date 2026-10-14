package com.acme.finance.closeops.reconciliation.budget;

import java.util.List;
import java.util.Optional;

/** Keeps reconciliation summaries by code. */
public interface ReconciliationSummaryStore {
    Optional<ReconciliationSummary> find(String code);

    void save(ReconciliationSummary item);

    boolean remove(String code);

    List<ReconciliationSummary> list();
}

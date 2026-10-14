package com.acme.finance.closeops.reconciliation.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps lenient reconciliation summaries by code. */
public interface LenientReconciliationSummaryStore {
    Optional<LenientReconciliationSummary> find(String code);

    void save(LenientReconciliationSummary item);

    boolean remove(String code);

    List<LenientReconciliationSummary> list();
}

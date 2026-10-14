package com.acme.finance.closeops.consolidation.quota;

import java.util.List;
import java.util.Optional;

/** Keeps consolidation summaries by code. */
public interface ConsolidationSummaryStore {
    Optional<ConsolidationSummary> find(String code);

    void save(ConsolidationSummary item);

    boolean remove(String code);

    List<ConsolidationSummary> list();
}

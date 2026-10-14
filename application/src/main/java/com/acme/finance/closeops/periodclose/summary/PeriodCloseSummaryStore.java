package com.acme.finance.closeops.periodclose.summary;

import java.util.List;
import java.util.Optional;

/** Keeps period close summaries by code. */
public interface PeriodCloseSummaryStore {
    Optional<PeriodCloseSummary> find(String code);

    void save(PeriodCloseSummary item);

    boolean remove(String code);

    List<PeriodCloseSummary> list();
}

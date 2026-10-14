package com.acme.finance.cashmgmt.sweep.segment;

import java.util.List;
import java.util.Optional;

/** Keeps sweep summaries by code. */
public interface SweepSummaryStore {
    Optional<SweepSummary> find(String code);

    void save(SweepSummary item);

    boolean remove(String code);

    List<SweepSummary> list();
}

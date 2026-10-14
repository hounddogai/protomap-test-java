package com.acme.finance.revrec.schedule.rule;

import java.util.List;
import java.util.Optional;

/** Keeps capped schedule summaries by code. */
public interface CappedScheduleSummaryStore {
    Optional<CappedScheduleSummary> find(String code);

    void save(CappedScheduleSummary item);

    boolean remove(String code);

    List<CappedScheduleSummary> list();
}

package com.acme.finance.revrec.schedule.summary;

import java.util.List;
import java.util.Optional;

/** Keeps schedule summaries by code. */
public interface ScheduleSummaryStore {
    Optional<ScheduleSummary> find(String code);

    void save(ScheduleSummary item);

    boolean remove(String code);

    List<ScheduleSummary> list();
}

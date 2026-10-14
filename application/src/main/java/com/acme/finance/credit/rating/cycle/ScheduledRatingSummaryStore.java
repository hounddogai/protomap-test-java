package com.acme.finance.credit.rating.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled rating summaries by code. */
public interface ScheduledRatingSummaryStore {
    Optional<ScheduledRatingSummary> find(String code);

    void save(ScheduledRatingSummary item);

    boolean remove(String code);

    List<ScheduledRatingSummary> list();
}

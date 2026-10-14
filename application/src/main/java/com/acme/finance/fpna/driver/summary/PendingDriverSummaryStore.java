package com.acme.finance.fpna.driver.summary;

import java.util.List;
import java.util.Optional;

/** Keeps pending driver summaries by code. */
public interface PendingDriverSummaryStore {
    Optional<PendingDriverSummary> find(String code);

    void save(PendingDriverSummary item);

    boolean remove(String code);

    List<PendingDriverSummary> list();
}

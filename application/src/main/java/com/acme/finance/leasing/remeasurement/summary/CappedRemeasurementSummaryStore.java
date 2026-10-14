package com.acme.finance.leasing.remeasurement.summary;

import java.util.List;
import java.util.Optional;

/** Keeps capped remeasurement summaries by code. */
public interface CappedRemeasurementSummaryStore {
    Optional<CappedRemeasurementSummary> find(String code);

    void save(CappedRemeasurementSummary item);

    boolean remove(String code);

    List<CappedRemeasurementSummary> list();
}

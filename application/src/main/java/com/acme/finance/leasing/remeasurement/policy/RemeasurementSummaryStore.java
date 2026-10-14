package com.acme.finance.leasing.remeasurement.policy;

import java.util.List;
import java.util.Optional;

/** Keeps remeasurement summaries by code. */
public interface RemeasurementSummaryStore {
    Optional<RemeasurementSummary> find(String code);

    void save(RemeasurementSummary item);

    boolean remove(String code);

    List<RemeasurementSummary> list();
}

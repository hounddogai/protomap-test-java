package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import java.util.List;
import java.util.Optional;

/** Keeps rolling remeasurement summaries by code. */
public interface RollingRemeasurementSummaryStore {
    Optional<RollingRemeasurementSummary> find(String code);

    void save(RollingRemeasurementSummary item);

    boolean remove(String code);

    List<RollingRemeasurementSummary> list();
}

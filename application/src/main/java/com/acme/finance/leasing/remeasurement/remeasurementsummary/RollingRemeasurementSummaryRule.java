package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import java.util.List;

/** A rule a rolling remeasurement summary must pass. Check returns its problems, or none. */
public interface RollingRemeasurementSummaryRule {
    List<String> check(RollingRemeasurementSummary item);
}

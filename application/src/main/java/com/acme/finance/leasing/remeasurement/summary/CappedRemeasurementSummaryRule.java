package com.acme.finance.leasing.remeasurement.summary;

import java.util.List;

/** A rule a capped remeasurement summary must pass. Check returns its problems, or none. */
public interface CappedRemeasurementSummaryRule {
    List<String> check(CappedRemeasurementSummary item);
}

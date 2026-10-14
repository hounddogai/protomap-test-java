package com.acme.finance.leasing.remeasurement.summary;

import java.util.List;

/** A rule a pending remeasurement rollup must pass. Check returns its problems, or none. */
public interface PendingRemeasurementRollupRule {
    List<String> check(PendingRemeasurementRollup item);
}

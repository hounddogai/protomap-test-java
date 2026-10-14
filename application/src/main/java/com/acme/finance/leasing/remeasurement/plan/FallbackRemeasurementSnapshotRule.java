package com.acme.finance.leasing.remeasurement.plan;

import java.util.List;

/** A rule a fallback remeasurement snapshot must pass. Check returns its problems, or none. */
public interface FallbackRemeasurementSnapshotRule {
    List<String> check(FallbackRemeasurementSnapshot item);
}

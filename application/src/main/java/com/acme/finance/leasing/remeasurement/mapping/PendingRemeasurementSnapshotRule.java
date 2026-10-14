package com.acme.finance.leasing.remeasurement.mapping;

import java.util.List;

/** A rule a pending remeasurement snapshot must pass. Check returns its problems, or none. */
public interface PendingRemeasurementSnapshotRule {
    List<String> check(PendingRemeasurementSnapshot item);
}

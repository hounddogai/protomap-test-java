package com.acme.finance.leasing.remeasurement.rollup;

import java.util.List;

/** A rule a remeasurement snapshot must pass. Check returns its problems, or none. */
public interface RemeasurementSnapshotRule {
    List<String> check(RemeasurementSnapshot item);
}

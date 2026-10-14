package com.acme.finance.leasing.remeasurement.mapping;

import java.util.List;

/** A rule a remeasurement checkpoint must pass. Check returns its problems, or none. */
public interface RemeasurementCheckpointRule {
    List<String> check(RemeasurementCheckpoint item);
}

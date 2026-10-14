package com.acme.finance.leasing.remeasurement.checkpoint;

import java.util.List;

/** A rule a capped remeasurement checkpoint must pass. Check returns its problems, or none. */
public interface CappedRemeasurementCheckpointRule {
    List<String> check(CappedRemeasurementCheckpoint item);
}

package com.acme.finance.leasing.remeasurement.score;

import java.util.List;

/** A rule a remeasurement score must pass. Check returns its problems, or none. */
public interface RemeasurementScoreRule {
    List<String> check(RemeasurementScore item);
}

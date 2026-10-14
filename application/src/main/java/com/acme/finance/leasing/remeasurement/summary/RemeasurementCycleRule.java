package com.acme.finance.leasing.remeasurement.summary;

import java.util.List;

/** A rule a remeasurement cycle must pass. Check returns its problems, or none. */
public interface RemeasurementCycleRule {
    List<String> check(RemeasurementCycle item);
}

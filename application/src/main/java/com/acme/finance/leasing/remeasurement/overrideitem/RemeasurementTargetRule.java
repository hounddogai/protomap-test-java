package com.acme.finance.leasing.remeasurement.overrideitem;

import java.util.List;

/** A rule a remeasurement target must pass. Check returns its problems, or none. */
public interface RemeasurementTargetRule {
    List<String> check(RemeasurementTarget item);
}

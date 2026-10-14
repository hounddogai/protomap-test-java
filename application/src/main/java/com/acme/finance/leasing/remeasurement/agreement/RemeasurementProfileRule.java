package com.acme.finance.leasing.remeasurement.agreement;

import java.util.List;

/** A rule a remeasurement profile must pass. Check returns its problems, or none. */
public interface RemeasurementProfileRule {
    List<String> check(RemeasurementProfile item);
}

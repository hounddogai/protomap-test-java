package com.acme.finance.leasing.remeasurement.agreement;

import java.util.List;

/** A rule a remeasurement baseline must pass. Check returns its problems, or none. */
public interface RemeasurementBaselineRule {
    List<String> check(RemeasurementBaseline item);
}

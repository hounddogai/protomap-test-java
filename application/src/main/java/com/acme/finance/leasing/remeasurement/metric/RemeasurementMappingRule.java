package com.acme.finance.leasing.remeasurement.metric;

import java.util.List;

/** A rule a remeasurement mapping must pass. Check returns its problems, or none. */
public interface RemeasurementMappingRule {
    List<String> check(RemeasurementMapping item);
}

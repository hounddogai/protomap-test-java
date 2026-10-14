package com.acme.finance.leasing.remeasurement.mapping;

import java.util.List;

/** A rule a rolling remeasurement mapping must pass. Check returns its problems, or none. */
public interface RollingRemeasurementMappingRule {
    List<String> check(RollingRemeasurementMapping item);
}

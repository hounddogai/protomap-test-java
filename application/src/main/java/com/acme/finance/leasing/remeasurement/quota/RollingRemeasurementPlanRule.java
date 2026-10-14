package com.acme.finance.leasing.remeasurement.quota;

import java.util.List;

/** A rule a rolling remeasurement plan must pass. Check returns its problems, or none. */
public interface RollingRemeasurementPlanRule {
    List<String> check(RollingRemeasurementPlan item);
}

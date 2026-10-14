package com.acme.finance.leasing.remeasurement.allocation;

import java.util.List;

/** A rule a remeasurement plan must pass. Check returns its problems, or none. */
public interface RemeasurementPlanRule {
    List<String> check(RemeasurementPlan item);
}

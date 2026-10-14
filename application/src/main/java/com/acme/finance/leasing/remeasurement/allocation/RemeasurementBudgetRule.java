package com.acme.finance.leasing.remeasurement.allocation;

import java.util.List;

/** A rule a remeasurement budget must pass. Check returns its problems, or none. */
public interface RemeasurementBudgetRule {
    List<String> check(RemeasurementBudget item);
}

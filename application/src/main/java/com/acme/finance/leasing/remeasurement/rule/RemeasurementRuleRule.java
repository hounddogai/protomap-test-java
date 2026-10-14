package com.acme.finance.leasing.remeasurement.rule;

import java.util.List;

/** A rule a remeasurement rule must pass. Check returns its problems, or none. */
public interface RemeasurementRuleRule {
    List<String> check(RemeasurementRule item);
}

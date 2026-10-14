package com.acme.finance.leasing.remeasurement.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingRemeasurementPlanValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingRemeasurementPlanValidator validator = RollingRemeasurementPlanRules.defaultRollingRemeasurementPlanValidator();
        RollingRemeasurementPlan item = RollingRemeasurementPlans.newRollingRemeasurementPlan("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

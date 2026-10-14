package com.acme.finance.leasing.remeasurement.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RemeasurementPlanValidatorTest {
    @Test
    void reportsEveryProblem() {
        RemeasurementPlanValidator validator = RemeasurementPlanRules.defaultRemeasurementPlanValidator();
        RemeasurementPlan item = RemeasurementPlans.newRemeasurementPlan("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

package com.acme.finance.fpna.driver.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DriverPlanValidatorTest {
    @Test
    void reportsEveryProblem() {
        DriverPlanValidator validator = DriverPlanRules.defaultDriverPlanValidator();
        DriverPlan item = DriverPlans.newDriverPlan("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

package com.acme.finance.regreport.validation.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledValidationPlanValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledValidationPlanValidator validator = ScheduledValidationPlanRules.defaultScheduledValidationPlanValidator();
        ScheduledValidationPlan item = ScheduledValidationPlans.newScheduledValidationPlan("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

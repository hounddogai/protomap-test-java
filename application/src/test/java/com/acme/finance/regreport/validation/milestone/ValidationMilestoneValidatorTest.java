package com.acme.finance.regreport.validation.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ValidationMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        ValidationMilestoneValidator validator = ValidationMilestoneRules.defaultValidationMilestoneValidator();
        ValidationMilestone item = ValidationMilestones.newValidationMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

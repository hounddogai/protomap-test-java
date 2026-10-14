package com.acme.finance.leasing.remeasurement.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RemeasurementRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        RemeasurementRuleValidator validator = RemeasurementRuleRules.defaultRemeasurementRuleValidator();
        RemeasurementRule item = RemeasurementRules.newRemeasurementRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

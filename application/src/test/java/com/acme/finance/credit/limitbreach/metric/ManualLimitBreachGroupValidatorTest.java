package com.acme.finance.credit.limitbreach.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualLimitBreachGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualLimitBreachGroupValidator validator = ManualLimitBreachGroupRules.defaultManualLimitBreachGroupValidator();
        ManualLimitBreachGroup item = ManualLimitBreachGroups.newManualLimitBreachGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

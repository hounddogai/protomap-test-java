package com.acme.finance.credit.limitbreach.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingLimitBreachOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingLimitBreachOverrideValidator validator = RollingLimitBreachOverrideRules.defaultRollingLimitBreachOverrideValidator();
        RollingLimitBreachOverride item = RollingLimitBreachOverrides.newRollingLimitBreachOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

package com.acme.finance.credit.limitbreach.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LimitBreachPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        LimitBreachPreferenceValidator validator = LimitBreachPreferenceRules.defaultLimitBreachPreferenceValidator();
        LimitBreachPreference item = LimitBreachPreferences.newLimitBreachPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

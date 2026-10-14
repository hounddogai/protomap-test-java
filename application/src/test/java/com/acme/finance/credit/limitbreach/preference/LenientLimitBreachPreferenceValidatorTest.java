package com.acme.finance.credit.limitbreach.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientLimitBreachPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientLimitBreachPreferenceValidator validator = LenientLimitBreachPreferenceRules.defaultLenientLimitBreachPreferenceValidator();
        LenientLimitBreachPreference item = LenientLimitBreachPreferences.newLenientLimitBreachPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

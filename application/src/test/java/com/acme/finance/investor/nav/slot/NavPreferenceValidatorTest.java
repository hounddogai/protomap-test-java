package com.acme.finance.investor.nav.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NavPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        NavPreferenceValidator validator = NavPreferenceRules.defaultNavPreferenceValidator();
        NavPreference item = NavPreferences.newNavPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

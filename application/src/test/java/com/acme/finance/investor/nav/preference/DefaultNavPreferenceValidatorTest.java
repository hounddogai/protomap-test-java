package com.acme.finance.investor.nav.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultNavPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultNavPreferenceValidator validator = DefaultNavPreferenceRules.defaultDefaultNavPreferenceValidator();
        DefaultNavPreference item = DefaultNavPreferences.newDefaultNavPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

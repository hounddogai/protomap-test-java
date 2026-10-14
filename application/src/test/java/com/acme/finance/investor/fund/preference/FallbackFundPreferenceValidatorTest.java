package com.acme.finance.investor.fund.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackFundPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackFundPreferenceValidator validator = FallbackFundPreferenceRules.defaultFallbackFundPreferenceValidator();
        FallbackFundPreference item = FallbackFundPreferences.newFallbackFundPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

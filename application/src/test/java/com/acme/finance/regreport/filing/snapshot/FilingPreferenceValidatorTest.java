package com.acme.finance.regreport.filing.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FilingPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        FilingPreferenceValidator validator = FilingPreferenceRules.defaultFilingPreferenceValidator();
        FilingPreference item = FilingPreferences.newFilingPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

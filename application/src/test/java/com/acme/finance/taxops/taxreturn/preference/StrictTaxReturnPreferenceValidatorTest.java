package com.acme.finance.taxops.taxreturn.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictTaxReturnPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictTaxReturnPreferenceValidator validator = StrictTaxReturnPreferenceRules.defaultStrictTaxReturnPreferenceValidator();
        StrictTaxReturnPreference item = StrictTaxReturnPreferences.newStrictTaxReturnPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

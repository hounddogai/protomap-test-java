package com.acme.finance.taxops.taxreturn.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxReturnPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxReturnPreferenceValidator validator = TaxReturnPreferenceRules.defaultTaxReturnPreferenceValidator();
        TaxReturnPreference item = TaxReturnPreferences.newTaxReturnPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

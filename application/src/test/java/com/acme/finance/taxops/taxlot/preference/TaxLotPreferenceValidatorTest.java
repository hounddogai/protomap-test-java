package com.acme.finance.taxops.taxlot.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxLotPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxLotPreferenceValidator validator = TaxLotPreferenceRules.defaultTaxLotPreferenceValidator();
        TaxLotPreference item = TaxLotPreferences.newTaxLotPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

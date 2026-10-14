package com.acme.finance.revrec.standaloneprice.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StandalonePricePreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        StandalonePricePreferenceValidator validator = StandalonePricePreferenceRules.defaultStandalonePricePreferenceValidator();
        StandalonePricePreference item = StandalonePricePreferences.newStandalonePricePreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

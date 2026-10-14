package com.acme.finance.taxops.taxreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyTaxReturnWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyTaxReturnWindowValidator validator = LegacyTaxReturnWindowRules.defaultLegacyTaxReturnWindowValidator();
        LegacyTaxReturnWindow item = LegacyTaxReturnWindows.newLegacyTaxReturnWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

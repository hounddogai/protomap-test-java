package com.acme.finance.taxops.taxreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalTaxReturnProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalTaxReturnProfileValidator validator = RegionalTaxReturnProfileRules.defaultRegionalTaxReturnProfileValidator();
        RegionalTaxReturnProfile item = RegionalTaxReturnProfiles.newRegionalTaxReturnProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

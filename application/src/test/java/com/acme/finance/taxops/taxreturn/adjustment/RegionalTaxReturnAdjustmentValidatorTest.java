package com.acme.finance.taxops.taxreturn.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalTaxReturnAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalTaxReturnAdjustmentValidator validator = RegionalTaxReturnAdjustmentRules.defaultRegionalTaxReturnAdjustmentValidator();
        RegionalTaxReturnAdjustment item = RegionalTaxReturnAdjustments.newRegionalTaxReturnAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

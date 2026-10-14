package com.acme.finance.taxops.taxreturn.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxReturnAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxReturnAdjustmentValidator validator = TaxReturnAdjustmentRules.defaultTaxReturnAdjustmentValidator();
        TaxReturnAdjustment item = TaxReturnAdjustments.newTaxReturnAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

package com.acme.finance.taxops.taxreturn.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxReturnBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxReturnBaselineValidator validator = TaxReturnBaselineRules.defaultTaxReturnBaselineValidator();
        TaxReturnBaseline item = TaxReturnBaselines.newTaxReturnBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

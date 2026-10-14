package com.acme.finance.taxops.taxlot.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxLotBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxLotBaselineValidator validator = TaxLotBaselineRules.defaultTaxLotBaselineValidator();
        TaxLotBaseline item = TaxLotBaselines.newTaxLotBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

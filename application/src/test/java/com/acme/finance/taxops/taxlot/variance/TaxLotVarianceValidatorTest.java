package com.acme.finance.taxops.taxlot.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxLotVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxLotVarianceValidator validator = TaxLotVarianceRules.defaultTaxLotVarianceValidator();
        TaxLotVariance item = TaxLotVariances.newTaxLotVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

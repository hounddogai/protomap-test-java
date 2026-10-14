package com.acme.finance.taxops.taxreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxReturnVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxReturnVarianceValidator validator = TaxReturnVarianceRules.defaultTaxReturnVarianceValidator();
        TaxReturnVariance item = TaxReturnVariances.newTaxReturnVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

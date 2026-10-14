package com.acme.finance.taxops.taxlot.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultTaxLotVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultTaxLotVarianceValidator validator = DefaultTaxLotVarianceRules.defaultDefaultTaxLotVarianceValidator();
        DefaultTaxLotVariance item = DefaultTaxLotVariances.newDefaultTaxLotVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

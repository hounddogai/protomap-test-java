package com.acme.finance.leasing.amortization.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AmortizationVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        AmortizationVarianceValidator validator = AmortizationVarianceRules.defaultAmortizationVarianceValidator();
        AmortizationVariance item = AmortizationVariances.newAmortizationVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

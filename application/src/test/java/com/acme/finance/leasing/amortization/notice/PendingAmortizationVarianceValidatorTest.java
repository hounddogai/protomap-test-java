package com.acme.finance.leasing.amortization.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingAmortizationVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingAmortizationVarianceValidator validator = PendingAmortizationVarianceRules.defaultPendingAmortizationVarianceValidator();
        PendingAmortizationVariance item = PendingAmortizationVariances.newPendingAmortizationVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

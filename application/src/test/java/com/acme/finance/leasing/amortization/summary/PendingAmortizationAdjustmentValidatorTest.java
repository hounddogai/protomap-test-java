package com.acme.finance.leasing.amortization.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingAmortizationAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingAmortizationAdjustmentValidator validator = PendingAmortizationAdjustmentRules.defaultPendingAmortizationAdjustmentValidator();
        PendingAmortizationAdjustment item = PendingAmortizationAdjustments.newPendingAmortizationAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

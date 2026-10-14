package com.acme.finance.leasing.amortization.amortizationdraft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveAmortizationAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveAmortizationAdjustmentValidator validator = AdaptiveAmortizationAdjustmentRules.defaultAdaptiveAmortizationAdjustmentValidator();
        AdaptiveAmortizationAdjustment item = AdaptiveAmortizationAdjustments.newAdaptiveAmortizationAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

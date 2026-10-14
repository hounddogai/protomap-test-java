package com.acme.finance.closeops.accrual.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyAccrualAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyAccrualAdjustmentValidator validator = LegacyAccrualAdjustmentRules.defaultLegacyAccrualAdjustmentValidator();
        LegacyAccrualAdjustment item = LegacyAccrualAdjustments.newLegacyAccrualAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

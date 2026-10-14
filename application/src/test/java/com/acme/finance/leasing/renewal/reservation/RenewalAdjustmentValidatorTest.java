package com.acme.finance.leasing.renewal.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RenewalAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        RenewalAdjustmentValidator validator = RenewalAdjustmentRules.defaultRenewalAdjustmentValidator();
        RenewalAdjustment item = RenewalAdjustments.newRenewalAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

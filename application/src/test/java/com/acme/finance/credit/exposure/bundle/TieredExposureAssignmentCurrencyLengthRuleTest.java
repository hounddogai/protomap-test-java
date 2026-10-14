package com.acme.finance.credit.exposure.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredExposureAssignmentCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        TieredExposureAssignmentCurrencyLengthRule rule = new TieredExposureAssignmentCurrencyLengthRule(3600);
        TieredExposureAssignment item = TieredExposureAssignments.newTieredExposureAssignment("x", "y");
        item.setCurrency("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

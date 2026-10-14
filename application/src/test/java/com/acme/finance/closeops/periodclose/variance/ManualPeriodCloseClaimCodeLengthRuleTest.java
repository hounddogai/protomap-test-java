package com.acme.finance.closeops.periodclose.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualPeriodCloseClaimCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ManualPeriodCloseClaimCodeLengthRule rule = new ManualPeriodCloseClaimCodeLengthRule(32);
        ManualPeriodCloseClaim item = ManualPeriodCloseClaims.newManualPeriodCloseClaim("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

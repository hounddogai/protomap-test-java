package com.acme.finance.closeops.periodclose.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualPeriodCloseClaimEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        ManualPeriodCloseClaimEntityCodeLengthRule rule = new ManualPeriodCloseClaimEntityCodeLengthRule(255);
        ManualPeriodCloseClaim item = ManualPeriodCloseClaims.newManualPeriodCloseClaim("x", "y");
        item.setEntityCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

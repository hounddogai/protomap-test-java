package com.acme.finance.closeops.accrual.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualTargetChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        AccrualTargetChannelLengthRule rule = new AccrualTargetChannelLengthRule(32);
        AccrualTarget item = AccrualTargets.newAccrualTarget("x", "y");
        item.setChannel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.leasing.renewal.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalAdjustmentChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        RenewalAdjustmentChannelLengthRule rule = new RenewalAdjustmentChannelLengthRule(64);
        RenewalAdjustment item = RenewalAdjustments.newRenewalAdjustment("x", "y");
        item.setChannel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

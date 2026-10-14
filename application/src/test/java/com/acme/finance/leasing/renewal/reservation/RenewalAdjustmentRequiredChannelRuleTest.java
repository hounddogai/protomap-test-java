package com.acme.finance.leasing.renewal.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalAdjustmentRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        RenewalAdjustmentRequiredChannelRule rule = new RenewalAdjustmentRequiredChannelRule("renewal adjustment needs this field");
        RenewalAdjustment item = RenewalAdjustments.newRenewalAdjustment("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

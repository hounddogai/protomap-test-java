package com.acme.finance.leasing.renewal.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalAdjustmentCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        RenewalAdjustmentCountryLengthRule rule = new RenewalAdjustmentCountryLengthRule(80);
        RenewalAdjustment item = RenewalAdjustments.newRenewalAdjustment("x", "y");
        item.setCountry("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

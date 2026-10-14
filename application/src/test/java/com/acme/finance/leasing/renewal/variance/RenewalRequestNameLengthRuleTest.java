package com.acme.finance.leasing.renewal.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalRequestNameLengthRuleTest {
    @Test
    void flagsALongName() {
        RenewalRequestNameLengthRule rule = new RenewalRequestNameLengthRule(32);
        RenewalRequest item = RenewalRequests.newRenewalRequest("x", "y");
        item.setName("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

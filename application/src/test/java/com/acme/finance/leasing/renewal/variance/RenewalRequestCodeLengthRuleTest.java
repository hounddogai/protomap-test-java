package com.acme.finance.leasing.renewal.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalRequestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RenewalRequestCodeLengthRule rule = new RenewalRequestCodeLengthRule(255);
        RenewalRequest item = RenewalRequests.newRenewalRequest("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

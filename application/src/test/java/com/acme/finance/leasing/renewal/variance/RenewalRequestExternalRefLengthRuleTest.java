package com.acme.finance.leasing.renewal.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalRequestExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        RenewalRequestExternalRefLengthRule rule = new RenewalRequestExternalRefLengthRule(1000);
        RenewalRequest item = RenewalRequests.newRenewalRequest("x", "y");
        item.setExternalRef("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

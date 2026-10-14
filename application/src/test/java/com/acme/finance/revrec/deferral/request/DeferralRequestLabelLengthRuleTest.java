package com.acme.finance.revrec.deferral.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralRequestLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        DeferralRequestLabelLengthRule rule = new DeferralRequestLabelLengthRule(1000);
        DeferralRequest item = DeferralRequests.newDeferralRequest("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.revrec.deferral.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralRequestUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        DeferralRequestUpdatedAtRangeRule rule = new DeferralRequestUpdatedAtRangeRule(16, 255);
        DeferralRequest item = DeferralRequests.newDeferralRequest("x", "y");
        item.setUpdatedAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

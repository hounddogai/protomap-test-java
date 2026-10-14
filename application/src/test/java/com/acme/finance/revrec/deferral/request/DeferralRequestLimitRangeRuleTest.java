package com.acme.finance.revrec.deferral.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralRequestLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        DeferralRequestLimitRangeRule rule = new DeferralRequestLimitRangeRule(80, 255);
        DeferralRequest item = DeferralRequests.newDeferralRequest("x", "y");
        item.setLimit(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

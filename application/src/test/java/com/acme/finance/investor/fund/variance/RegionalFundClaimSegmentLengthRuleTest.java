package com.acme.finance.investor.fund.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalFundClaimSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        RegionalFundClaimSegmentLengthRule rule = new RegionalFundClaimSegmentLengthRule(86400);
        RegionalFundClaim item = RegionalFundClaims.newRegionalFundClaim("x", "y");
        item.setSegment("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.investor.fund.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalFundClaimRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        RegionalFundClaimRequiredSegmentRule rule = new RegionalFundClaimRequiredSegmentRule("regional fund claim needs this field");
        RegionalFundClaim item = RegionalFundClaims.newRegionalFundClaim("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

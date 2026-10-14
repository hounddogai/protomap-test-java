package com.acme.finance.investor.fund.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalFundClaimGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        RegionalFundClaimGraceDaysRangeRule rule = new RegionalFundClaimGraceDaysRangeRule(3600, 86400);
        RegionalFundClaim item = RegionalFundClaims.newRegionalFundClaim("x", "y");
        item.setGraceDays(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

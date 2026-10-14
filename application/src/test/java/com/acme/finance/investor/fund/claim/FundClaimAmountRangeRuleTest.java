package com.acme.finance.investor.fund.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundClaimAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        FundClaimAmountRangeRule rule = new FundClaimAmountRangeRule(4.8, 4586.6);
        FundClaim item = FundClaims.newFundClaim("x", "y");
        item.setAmount(4588.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

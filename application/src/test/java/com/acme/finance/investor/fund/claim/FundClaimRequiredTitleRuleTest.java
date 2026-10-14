package com.acme.finance.investor.fund.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundClaimRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        FundClaimRequiredTitleRule rule = new FundClaimRequiredTitleRule("fund claim needs this field");
        FundClaim item = FundClaims.newFundClaim("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

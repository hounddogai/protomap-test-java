package com.acme.finance.cashmgmt.liquidity.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingLiquidityAgreementRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        PendingLiquidityAgreementRequiredTitleRule rule = new PendingLiquidityAgreementRequiredTitleRule("pending liquidity agreement needs a value");
        PendingLiquidityAgreement item = PendingLiquidityAgreements.newPendingLiquidityAgreement("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.cashmgmt.liquidity.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingLiquidityAgreementRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PendingLiquidityAgreementRequiredCodeRule rule = new PendingLiquidityAgreementRequiredCodeRule("pending liquidity agreement needs a value");
        PendingLiquidityAgreement item = PendingLiquidityAgreements.newPendingLiquidityAgreement("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.cashmgmt.liquidity.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedLiquidityAgreementRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        CappedLiquidityAgreementRequiredNameRule rule = new CappedLiquidityAgreementRequiredNameRule("capped liquidity agreement needs a value");
        CappedLiquidityAgreement item = CappedLiquidityAgreements.newCappedLiquidityAgreement("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

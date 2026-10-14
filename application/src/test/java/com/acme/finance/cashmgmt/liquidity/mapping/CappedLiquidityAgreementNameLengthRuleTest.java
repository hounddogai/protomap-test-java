package com.acme.finance.cashmgmt.liquidity.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedLiquidityAgreementNameLengthRuleTest {
    @Test
    void flagsALongName() {
        CappedLiquidityAgreementNameLengthRule rule = new CappedLiquidityAgreementNameLengthRule(32);
        CappedLiquidityAgreement item = CappedLiquidityAgreements.newCappedLiquidityAgreement("x", "y");
        item.setName("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

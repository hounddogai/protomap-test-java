package com.acme.finance.cashmgmt.liquidity.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityAgreementLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        LiquidityAgreementLabelLengthRule rule = new LiquidityAgreementLabelLengthRule(255);
        LiquidityAgreement item = LiquidityAgreements.newLiquidityAgreement("x", "y");
        item.setLabel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

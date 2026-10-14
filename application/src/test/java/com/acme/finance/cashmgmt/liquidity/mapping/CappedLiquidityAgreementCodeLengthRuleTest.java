package com.acme.finance.cashmgmt.liquidity.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedLiquidityAgreementCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CappedLiquidityAgreementCodeLengthRule rule = new CappedLiquidityAgreementCodeLengthRule(32);
        CappedLiquidityAgreement item = CappedLiquidityAgreements.newCappedLiquidityAgreement("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

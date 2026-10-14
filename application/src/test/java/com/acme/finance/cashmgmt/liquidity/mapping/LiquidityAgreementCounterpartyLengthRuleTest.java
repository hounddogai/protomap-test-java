package com.acme.finance.cashmgmt.liquidity.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityAgreementCounterpartyLengthRuleTest {
    @Test
    void flagsALongCounterparty() {
        LiquidityAgreementCounterpartyLengthRule rule = new LiquidityAgreementCounterpartyLengthRule(80);
        LiquidityAgreement item = LiquidityAgreements.newLiquidityAgreement("x", "y");
        item.setCounterparty("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCounterparty("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

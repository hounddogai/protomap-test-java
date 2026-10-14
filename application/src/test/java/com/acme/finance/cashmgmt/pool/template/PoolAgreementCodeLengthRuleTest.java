package com.acme.finance.cashmgmt.pool.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolAgreementCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PoolAgreementCodeLengthRule rule = new PoolAgreementCodeLengthRule(16);
        PoolAgreement item = PoolAgreements.newPoolAgreement("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

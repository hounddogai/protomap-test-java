package com.acme.finance.cashmgmt.pool.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolAgreementRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        PoolAgreementRegionLengthRule rule = new PoolAgreementRegionLengthRule(80);
        PoolAgreement item = PoolAgreements.newPoolAgreement("x", "y");
        item.setRegion("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

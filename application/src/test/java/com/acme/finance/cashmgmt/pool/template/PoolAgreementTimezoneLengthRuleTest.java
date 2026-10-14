package com.acme.finance.cashmgmt.pool.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolAgreementTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        PoolAgreementTimezoneLengthRule rule = new PoolAgreementTimezoneLengthRule(3600);
        PoolAgreement item = PoolAgreements.newPoolAgreement("x", "y");
        item.setTimezone("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

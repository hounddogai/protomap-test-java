package com.acme.finance.cashmgmt.pool.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolQuotaLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        PoolQuotaLabelLengthRule rule = new PoolQuotaLabelLengthRule(1000);
        PoolQuota item = PoolQuotas.newPoolQuota("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

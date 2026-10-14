package com.acme.finance.cashmgmt.pool.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolQuotaUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        PoolQuotaUpdatedAtRangeRule rule = new PoolQuotaUpdatedAtRangeRule(64, 3600);
        PoolQuota item = PoolQuotas.newPoolQuota("x", "y");
        item.setUpdatedAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

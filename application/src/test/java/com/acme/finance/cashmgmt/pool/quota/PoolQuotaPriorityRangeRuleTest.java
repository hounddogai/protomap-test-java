package com.acme.finance.cashmgmt.pool.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolQuotaPriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        PoolQuotaPriorityRangeRule rule = new PoolQuotaPriorityRangeRule(80, 120);
        PoolQuota item = PoolQuotas.newPoolQuota("x", "y");
        item.setPriority(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

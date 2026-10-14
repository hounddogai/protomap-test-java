package com.acme.finance.cashmgmt.pool.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolQuotaRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        PoolQuotaRequiredRegionRule rule = new PoolQuotaRequiredRegionRule("pool quota needs a value");
        PoolQuota item = PoolQuotas.newPoolQuota("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

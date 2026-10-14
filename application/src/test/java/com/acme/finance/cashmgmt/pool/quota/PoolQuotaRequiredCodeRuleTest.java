package com.acme.finance.cashmgmt.pool.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolQuotaRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PoolQuotaRequiredCodeRule rule = new PoolQuotaRequiredCodeRule("pool quota needs a value");
        PoolQuota item = PoolQuotas.newPoolQuota("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

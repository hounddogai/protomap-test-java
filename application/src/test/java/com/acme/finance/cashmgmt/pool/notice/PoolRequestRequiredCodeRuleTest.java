package com.acme.finance.cashmgmt.pool.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolRequestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PoolRequestRequiredCodeRule rule = new PoolRequestRequiredCodeRule("pool request needs an entry");
        PoolRequest item = PoolRequests.newPoolRequest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

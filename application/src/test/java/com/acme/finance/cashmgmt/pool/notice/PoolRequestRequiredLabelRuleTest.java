package com.acme.finance.cashmgmt.pool.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolRequestRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        PoolRequestRequiredLabelRule rule = new PoolRequestRequiredLabelRule("pool request needs this field");
        PoolRequest item = PoolRequests.newPoolRequest("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

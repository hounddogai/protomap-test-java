package com.acme.finance.cashmgmt.pool.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolRuleRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        PoolRuleRequiredChannelRule rule = new PoolRuleRequiredChannelRule("pool rule needs an entry");
        PoolRule item = PoolRules.newPoolRule("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

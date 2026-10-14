package com.acme.finance.cashmgmt.pool.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolGroupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PoolGroupRequiredCodeRule rule = new PoolGroupRequiredCodeRule("pool group needs an entry");
        PoolGroup item = PoolGroups.newPoolGroup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

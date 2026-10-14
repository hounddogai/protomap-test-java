package com.acme.finance.cashmgmt.pool.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolGroupRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        PoolGroupRequiredCategoryRule rule = new PoolGroupRequiredCategoryRule("pool group needs this field");
        PoolGroup item = PoolGroups.newPoolGroup("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

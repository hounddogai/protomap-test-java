package com.acme.finance.cashmgmt.pool.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolDigestRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PoolDigestRequiredNameRule rule = new PoolDigestRequiredNameRule("pool digest needs an entry");
        PoolDigest item = PoolDigests.newPoolDigest("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

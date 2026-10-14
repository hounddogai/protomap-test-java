package com.acme.finance.cashmgmt.pool.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolDigestNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        PoolDigestNotesLengthRule rule = new PoolDigestNotesLengthRule(3600);
        PoolDigest item = PoolDigests.newPoolDigest("x", "y");
        item.setNotes("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

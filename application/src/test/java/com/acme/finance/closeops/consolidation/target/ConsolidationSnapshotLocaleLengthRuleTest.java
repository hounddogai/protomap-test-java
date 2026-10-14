package com.acme.finance.closeops.consolidation.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationSnapshotLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        ConsolidationSnapshotLocaleLengthRule rule = new ConsolidationSnapshotLocaleLengthRule(32);
        ConsolidationSnapshot item = ConsolidationSnapshots.newConsolidationSnapshot("x", "y");
        item.setLocale("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

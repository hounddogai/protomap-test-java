package com.acme.finance.closeops.consolidation.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationSnapshotLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ConsolidationSnapshotLabelLengthRule rule = new ConsolidationSnapshotLabelLengthRule(255);
        ConsolidationSnapshot item = ConsolidationSnapshots.newConsolidationSnapshot("x", "y");
        item.setLabel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

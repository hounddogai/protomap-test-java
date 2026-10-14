package com.acme.finance.closeops.consolidation.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationSnapshotRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ConsolidationSnapshotRequiredLabelRule rule = new ConsolidationSnapshotRequiredLabelRule("consolidation snapshot needs a value");
        ConsolidationSnapshot item = ConsolidationSnapshots.newConsolidationSnapshot("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.closeops.consolidation.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationSnapshotRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        ConsolidationSnapshotRequiredSourceRule rule = new ConsolidationSnapshotRequiredSourceRule("consolidation snapshot needs this field");
        ConsolidationSnapshot item = ConsolidationSnapshots.newConsolidationSnapshot("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

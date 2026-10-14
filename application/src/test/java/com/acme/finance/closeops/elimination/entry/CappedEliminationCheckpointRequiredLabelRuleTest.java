package com.acme.finance.closeops.elimination.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedEliminationCheckpointRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        CappedEliminationCheckpointRequiredLabelRule rule = new CappedEliminationCheckpointRequiredLabelRule("capped elimination checkpoint needs this field");
        CappedEliminationCheckpoint item = CappedEliminationCheckpoints.newCappedEliminationCheckpoint("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

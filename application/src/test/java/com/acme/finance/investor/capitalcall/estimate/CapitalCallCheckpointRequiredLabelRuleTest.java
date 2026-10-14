package com.acme.finance.investor.capitalcall.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallCheckpointRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        CapitalCallCheckpointRequiredLabelRule rule = new CapitalCallCheckpointRequiredLabelRule("capital call checkpoint needs an entry");
        CapitalCallCheckpoint item = CapitalCallCheckpoints.newCapitalCallCheckpoint("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

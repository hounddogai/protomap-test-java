package com.acme.finance.investor.capitalcall.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallCheckpointRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        CapitalCallCheckpointRequiredNameRule rule = new CapitalCallCheckpointRequiredNameRule("capital call checkpoint needs a value");
        CapitalCallCheckpoint item = CapitalCallCheckpoints.newCapitalCallCheckpoint("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

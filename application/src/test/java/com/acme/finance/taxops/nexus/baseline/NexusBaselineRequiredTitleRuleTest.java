package com.acme.finance.taxops.nexus.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusBaselineRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        NexusBaselineRequiredTitleRule rule = new NexusBaselineRequiredTitleRule("nexus baseline needs a value");
        NexusBaseline item = NexusBaselines.newNexusBaseline("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

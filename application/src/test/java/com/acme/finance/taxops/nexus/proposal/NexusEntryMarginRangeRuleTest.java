package com.acme.finance.taxops.nexus.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusEntryMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        NexusEntryMarginRangeRule rule = new NexusEntryMarginRangeRule(8.5, 3011.4);
        NexusEntry item = NexusEntries.newNexusEntry("x", "y");
        item.setMargin(3012.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

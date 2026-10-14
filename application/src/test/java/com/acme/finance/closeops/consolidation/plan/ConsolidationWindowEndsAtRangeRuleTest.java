package com.acme.finance.closeops.consolidation.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationWindowEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        ConsolidationWindowEndsAtRangeRule rule = new ConsolidationWindowEndsAtRangeRule(16, 255);
        ConsolidationWindow item = ConsolidationWindows.newConsolidationWindow("x", "y");
        item.setEndsAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

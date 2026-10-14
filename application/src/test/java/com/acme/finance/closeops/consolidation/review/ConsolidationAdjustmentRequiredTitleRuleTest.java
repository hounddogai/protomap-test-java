package com.acme.finance.closeops.consolidation.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationAdjustmentRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ConsolidationAdjustmentRequiredTitleRule rule = new ConsolidationAdjustmentRequiredTitleRule("consolidation adjustment needs this field");
        ConsolidationAdjustment item = ConsolidationAdjustments.newConsolidationAdjustment("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

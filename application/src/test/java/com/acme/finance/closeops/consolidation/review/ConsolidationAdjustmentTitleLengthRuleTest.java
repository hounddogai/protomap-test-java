package com.acme.finance.closeops.consolidation.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationAdjustmentTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        ConsolidationAdjustmentTitleLengthRule rule = new ConsolidationAdjustmentTitleLengthRule(120);
        ConsolidationAdjustment item = ConsolidationAdjustments.newConsolidationAdjustment("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

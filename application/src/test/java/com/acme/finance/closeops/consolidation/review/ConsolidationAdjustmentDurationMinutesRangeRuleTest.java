package com.acme.finance.closeops.consolidation.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationAdjustmentDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        ConsolidationAdjustmentDurationMinutesRangeRule rule = new ConsolidationAdjustmentDurationMinutesRangeRule(120, 255);
        ConsolidationAdjustment item = ConsolidationAdjustments.newConsolidationAdjustment("x", "y");
        item.setDurationMinutes(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

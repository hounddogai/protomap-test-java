package com.acme.finance.closeops.consolidation.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationAdjustmentQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        ConsolidationAdjustmentQuantityRangeRule rule = new ConsolidationAdjustmentQuantityRangeRule(32, 3600);
        ConsolidationAdjustment item = ConsolidationAdjustments.newConsolidationAdjustment("x", "y");
        item.setQuantity(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.closeops.elimination.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationThresholdQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        EliminationThresholdQuantityRangeRule rule = new EliminationThresholdQuantityRangeRule(120, 120);
        EliminationThreshold item = EliminationThresholds.newEliminationThreshold("x", "y");
        item.setQuantity(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

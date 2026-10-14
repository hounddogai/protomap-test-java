package com.acme.finance.closeops.elimination.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationThresholdWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        EliminationThresholdWeightRangeRule rule = new EliminationThresholdWeightRangeRule(2.9, 4384.8);
        EliminationThreshold item = EliminationThresholds.newEliminationThreshold("x", "y");
        item.setWeight(4386.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

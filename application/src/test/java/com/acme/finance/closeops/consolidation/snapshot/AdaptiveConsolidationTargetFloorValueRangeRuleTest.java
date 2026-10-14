package com.acme.finance.closeops.consolidation.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveConsolidationTargetFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        AdaptiveConsolidationTargetFloorValueRangeRule rule = new AdaptiveConsolidationTargetFloorValueRangeRule(9.0, 3922.9);
        AdaptiveConsolidationTarget item = AdaptiveConsolidationTargets.newAdaptiveConsolidationTarget("x", "y");
        item.setFloorValue(3924.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

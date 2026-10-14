package com.acme.finance.closeops.consolidation.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalConsolidationRollupRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        SeasonalConsolidationRollupRatioRangeRule rule = new SeasonalConsolidationRollupRatioRangeRule(0.7, 626.7);
        SeasonalConsolidationRollup item = SeasonalConsolidationRollups.newSeasonalConsolidationRollup("x", "y");
        item.setRatio(628.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

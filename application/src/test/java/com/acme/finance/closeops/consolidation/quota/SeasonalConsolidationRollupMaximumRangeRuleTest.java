package com.acme.finance.closeops.consolidation.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalConsolidationRollupMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        SeasonalConsolidationRollupMaximumRangeRule rule = new SeasonalConsolidationRollupMaximumRangeRule(3.2, 3052.2);
        SeasonalConsolidationRollup item = SeasonalConsolidationRollups.newSeasonalConsolidationRollup("x", "y");
        item.setMaximum(3053.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

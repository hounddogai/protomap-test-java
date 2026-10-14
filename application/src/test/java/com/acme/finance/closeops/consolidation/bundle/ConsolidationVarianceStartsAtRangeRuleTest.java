package com.acme.finance.closeops.consolidation.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationVarianceStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        ConsolidationVarianceStartsAtRangeRule rule = new ConsolidationVarianceStartsAtRangeRule(16, 3600);
        ConsolidationVariance item = ConsolidationVariances.newConsolidationVariance("x", "y");
        item.setStartsAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

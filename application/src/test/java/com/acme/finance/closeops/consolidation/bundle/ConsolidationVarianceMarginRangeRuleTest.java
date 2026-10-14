package com.acme.finance.closeops.consolidation.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationVarianceMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        ConsolidationVarianceMarginRangeRule rule = new ConsolidationVarianceMarginRangeRule(3.3, 2881.6);
        ConsolidationVariance item = ConsolidationVariances.newConsolidationVariance("x", "y");
        item.setMargin(2883.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

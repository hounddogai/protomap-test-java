package com.acme.finance.closeops.consolidation.consolidationprofile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationTierMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        ConsolidationTierMarginRangeRule rule = new ConsolidationTierMarginRangeRule(2.4, 342.6);
        ConsolidationTier item = ConsolidationTiers.newConsolidationTier("x", "y");
        item.setMargin(344.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.closeops.consolidation.consolidationprofile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationTierRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        ConsolidationTierRetriesRangeRule rule = new ConsolidationTierRetriesRangeRule(16, 32);
        ConsolidationTier item = ConsolidationTiers.newConsolidationTier("x", "y");
        item.setRetries(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

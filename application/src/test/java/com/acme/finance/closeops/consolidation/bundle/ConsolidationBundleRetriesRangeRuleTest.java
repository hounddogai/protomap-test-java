package com.acme.finance.closeops.consolidation.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationBundleRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        ConsolidationBundleRetriesRangeRule rule = new ConsolidationBundleRetriesRangeRule(64, 3600);
        ConsolidationBundle item = ConsolidationBundles.newConsolidationBundle("x", "y");
        item.setRetries(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

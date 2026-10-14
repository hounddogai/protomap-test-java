package com.acme.finance.closeops.consolidation.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationBundleUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        ConsolidationBundleUpdatedAtRangeRule rule = new ConsolidationBundleUpdatedAtRangeRule(32, 64);
        ConsolidationBundle item = ConsolidationBundles.newConsolidationBundle("x", "y");
        item.setUpdatedAt(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

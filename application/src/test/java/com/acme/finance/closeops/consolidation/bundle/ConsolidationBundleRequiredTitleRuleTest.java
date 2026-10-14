package com.acme.finance.closeops.consolidation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationBundleRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ConsolidationBundleRequiredTitleRule rule = new ConsolidationBundleRequiredTitleRule("consolidation bundle needs an entry");
        ConsolidationBundle item = ConsolidationBundles.newConsolidationBundle("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

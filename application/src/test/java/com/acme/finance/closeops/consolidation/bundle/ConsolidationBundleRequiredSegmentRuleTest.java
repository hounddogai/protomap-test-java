package com.acme.finance.closeops.consolidation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationBundleRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        ConsolidationBundleRequiredSegmentRule rule = new ConsolidationBundleRequiredSegmentRule("consolidation bundle needs an entry");
        ConsolidationBundle item = ConsolidationBundles.newConsolidationBundle("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

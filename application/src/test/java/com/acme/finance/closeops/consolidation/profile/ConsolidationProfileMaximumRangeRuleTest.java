package com.acme.finance.closeops.consolidation.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationProfileMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        ConsolidationProfileMaximumRangeRule rule = new ConsolidationProfileMaximumRangeRule(2.7, 2419.8);
        ConsolidationProfile item = ConsolidationProfiles.newConsolidationProfile("x", "y");
        item.setMaximum(2421.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

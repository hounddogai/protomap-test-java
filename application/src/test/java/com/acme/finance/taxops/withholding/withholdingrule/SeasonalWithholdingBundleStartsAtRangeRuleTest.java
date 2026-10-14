package com.acme.finance.taxops.withholding.withholdingrule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalWithholdingBundleStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        SeasonalWithholdingBundleStartsAtRangeRule rule = new SeasonalWithholdingBundleStartsAtRangeRule(64, 86400);
        SeasonalWithholdingBundle item = SeasonalWithholdingBundles.newSeasonalWithholdingBundle("x", "y");
        item.setStartsAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.taxops.withholding.withholdingrule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalWithholdingBundleTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        SeasonalWithholdingBundleTenorDaysRangeRule rule = new SeasonalWithholdingBundleTenorDaysRangeRule(255, 255);
        SeasonalWithholdingBundle item = SeasonalWithholdingBundles.newSeasonalWithholdingBundle("x", "y");
        item.setTenorDays(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.taxops.withholding.withholdingrule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalWithholdingBundleSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        SeasonalWithholdingBundleSummaryLengthRule rule = new SeasonalWithholdingBundleSummaryLengthRule(255);
        SeasonalWithholdingBundle item = SeasonalWithholdingBundles.newSeasonalWithholdingBundle("x", "y");
        item.setSummary("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

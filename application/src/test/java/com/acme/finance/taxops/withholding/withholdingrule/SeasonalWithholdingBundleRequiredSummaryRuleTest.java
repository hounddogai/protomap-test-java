package com.acme.finance.taxops.withholding.withholdingrule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalWithholdingBundleRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        SeasonalWithholdingBundleRequiredSummaryRule rule = new SeasonalWithholdingBundleRequiredSummaryRule("seasonal withholding bundle needs an entry");
        SeasonalWithholdingBundle item = SeasonalWithholdingBundles.newSeasonalWithholdingBundle("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

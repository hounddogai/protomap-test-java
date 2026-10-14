package com.acme.finance.taxops.filing.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingBundleTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        FilingBundleTenorDaysRangeRule rule = new FilingBundleTenorDaysRangeRule(64, 80);
        FilingBundle item = FilingBundles.newFilingBundle("x", "y");
        item.setTenorDays(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

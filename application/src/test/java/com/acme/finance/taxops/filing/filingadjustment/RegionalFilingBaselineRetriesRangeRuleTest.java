package com.acme.finance.taxops.filing.filingadjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalFilingBaselineRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        RegionalFilingBaselineRetriesRangeRule rule = new RegionalFilingBaselineRetriesRangeRule(16, 1000);
        RegionalFilingBaseline item = RegionalFilingBaselines.newRegionalFilingBaseline("x", "y");
        item.setRetries(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

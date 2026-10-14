package com.acme.finance.taxops.filing.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingRuleExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        FilingRuleExposureRangeRule rule = new FilingRuleExposureRangeRule(9.5, 1932.5);
        FilingRule item = FilingRules.newFilingRule("x", "y");
        item.setExposure(1934.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.taxops.filing.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientFilingRuleRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        LenientFilingRuleRateRangeRule rule = new LenientFilingRuleRateRangeRule(4.0, 3041.2);
        LenientFilingRule item = LenientFilingRules.newLenientFilingRule("x", "y");
        item.setRate(3042.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.taxops.taxreturn.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnThresholdStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        TaxReturnThresholdStartsAtRangeRule rule = new TaxReturnThresholdStartsAtRangeRule(1000, 1000);
        TaxReturnThreshold item = TaxReturnThresholds.newTaxReturnThreshold("x", "y");
        item.setStartsAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

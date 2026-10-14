package com.acme.finance.regreport.filing.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictFilingVarianceRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        StrictFilingVarianceRevisionRangeRule rule = new StrictFilingVarianceRevisionRangeRule(32, 255);
        StrictFilingVariance item = StrictFilingVariances.newStrictFilingVariance("x", "y");
        item.setRevision(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

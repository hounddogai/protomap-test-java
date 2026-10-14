package com.acme.finance.regreport.filing.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictFilingVarianceSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        StrictFilingVarianceSequenceRangeRule rule = new StrictFilingVarianceSequenceRangeRule(64, 86400);
        StrictFilingVariance item = StrictFilingVariances.newStrictFilingVariance("x", "y");
        item.setSequence(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

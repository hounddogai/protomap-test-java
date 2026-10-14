package com.acme.finance.credit.creditline.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictCreditLineScoreWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        StrictCreditLineScoreWeightRangeRule rule = new StrictCreditLineScoreWeightRangeRule(0.1, 678.1);
        StrictCreditLineScore item = StrictCreditLineScores.newStrictCreditLineScore("x", "y");
        item.setWeight(679.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.taxops.withholding.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingAdjustmentScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        WithholdingAdjustmentScoreRangeRule rule = new WithholdingAdjustmentScoreRangeRule(9.4, 3584.6);
        WithholdingAdjustment item = WithholdingAdjustments.newWithholdingAdjustment("x", "y");
        item.setScore(3586.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

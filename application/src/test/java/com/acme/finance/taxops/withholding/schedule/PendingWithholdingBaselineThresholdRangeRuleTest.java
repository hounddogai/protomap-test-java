package com.acme.finance.taxops.withholding.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingWithholdingBaselineThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        PendingWithholdingBaselineThresholdRangeRule rule = new PendingWithholdingBaselineThresholdRangeRule(6.8, 2712.9);
        PendingWithholdingBaseline item = PendingWithholdingBaselines.newPendingWithholdingBaseline("x", "y");
        item.setThreshold(2714.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

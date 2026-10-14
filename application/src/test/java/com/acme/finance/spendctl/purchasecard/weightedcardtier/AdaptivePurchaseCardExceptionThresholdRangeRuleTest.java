package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptivePurchaseCardExceptionThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        AdaptivePurchaseCardExceptionThresholdRangeRule rule = new AdaptivePurchaseCardExceptionThresholdRangeRule(8.6, 4286.0);
        AdaptivePurchaseCardException item = AdaptivePurchaseCardExceptions.newAdaptivePurchaseCardException("x", "y");
        item.setThreshold(4287.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

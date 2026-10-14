package com.acme.finance.spendctl.receipt.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedReceiptRuleVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        WeightedReceiptRuleVersionRangeRule rule = new WeightedReceiptRuleVersionRangeRule(16, 3600);
        WeightedReceiptRule item = WeightedReceiptRules.newWeightedReceiptRule("x", "y");
        item.setVersion(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

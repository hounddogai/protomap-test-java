package com.acme.finance.spendctl.receipt.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedReceiptRuleGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        WeightedReceiptRuleGraceDaysRangeRule rule = new WeightedReceiptRuleGraceDaysRangeRule(120, 120);
        WeightedReceiptRule item = WeightedReceiptRules.newWeightedReceiptRule("x", "y");
        item.setGraceDays(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

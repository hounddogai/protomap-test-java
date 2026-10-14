package com.acme.finance.spendctl.receipt.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedReceiptRuleNameLengthRuleTest {
    @Test
    void flagsALongName() {
        WeightedReceiptRuleNameLengthRule rule = new WeightedReceiptRuleNameLengthRule(32);
        WeightedReceiptRule item = WeightedReceiptRules.newWeightedReceiptRule("x", "y");
        item.setName("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

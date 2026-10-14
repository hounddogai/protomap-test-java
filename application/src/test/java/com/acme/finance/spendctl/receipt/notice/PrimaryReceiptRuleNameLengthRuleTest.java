package com.acme.finance.spendctl.receipt.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryReceiptRuleNameLengthRuleTest {
    @Test
    void flagsALongName() {
        PrimaryReceiptRuleNameLengthRule rule = new PrimaryReceiptRuleNameLengthRule(120);
        PrimaryReceiptRule item = PrimaryReceiptRules.newPrimaryReceiptRule("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

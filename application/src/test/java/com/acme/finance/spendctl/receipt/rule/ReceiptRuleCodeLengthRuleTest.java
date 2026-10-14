package com.acme.finance.spendctl.receipt.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptRuleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ReceiptRuleCodeLengthRule rule = new ReceiptRuleCodeLengthRule(64);
        ReceiptRule item = ReceiptRules.newReceiptRule("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

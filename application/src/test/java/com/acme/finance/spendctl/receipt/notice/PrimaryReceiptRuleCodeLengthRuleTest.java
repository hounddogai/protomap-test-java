package com.acme.finance.spendctl.receipt.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryReceiptRuleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PrimaryReceiptRuleCodeLengthRule rule = new PrimaryReceiptRuleCodeLengthRule(255);
        PrimaryReceiptRule item = PrimaryReceiptRules.newPrimaryReceiptRule("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

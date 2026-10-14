package com.acme.finance.spendctl.receipt.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptRuleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ReceiptRuleRequiredCodeRule rule = new ReceiptRuleRequiredCodeRule("receipt rule needs a value");
        ReceiptRule item = ReceiptRules.newReceiptRule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

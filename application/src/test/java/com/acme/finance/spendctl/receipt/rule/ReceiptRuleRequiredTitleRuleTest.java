package com.acme.finance.spendctl.receipt.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptRuleRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ReceiptRuleRequiredTitleRule rule = new ReceiptRuleRequiredTitleRule("receipt rule needs an entry");
        ReceiptRule item = ReceiptRules.newReceiptRule("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

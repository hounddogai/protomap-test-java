package com.acme.finance.spendctl.receipt.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryReceiptRuleRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PrimaryReceiptRuleRequiredNameRule rule = new PrimaryReceiptRuleRequiredNameRule("primary receipt rule needs an entry");
        PrimaryReceiptRule item = PrimaryReceiptRules.newPrimaryReceiptRule("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

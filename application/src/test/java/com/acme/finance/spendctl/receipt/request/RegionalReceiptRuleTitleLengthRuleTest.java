package com.acme.finance.spendctl.receipt.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalReceiptRuleTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        RegionalReceiptRuleTitleLengthRule rule = new RegionalReceiptRuleTitleLengthRule(120);
        RegionalReceiptRule item = RegionalReceiptRules.newRegionalReceiptRule("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

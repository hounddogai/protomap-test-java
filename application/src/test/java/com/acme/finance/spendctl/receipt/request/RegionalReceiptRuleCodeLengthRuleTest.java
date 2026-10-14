package com.acme.finance.spendctl.receipt.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalReceiptRuleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RegionalReceiptRuleCodeLengthRule rule = new RegionalReceiptRuleCodeLengthRule(86400);
        RegionalReceiptRule item = RegionalReceiptRules.newRegionalReceiptRule("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.spendctl.receipt.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalReceiptRuleRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        RegionalReceiptRuleRequiredTitleRule rule = new RegionalReceiptRuleRequiredTitleRule("regional receipt rule needs this field");
        RegionalReceiptRule item = RegionalReceiptRules.newRegionalReceiptRule("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

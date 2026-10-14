package com.acme.finance.spendctl.receipt.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalReceiptRuleUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        RegionalReceiptRuleUpdatedAtRangeRule rule = new RegionalReceiptRuleUpdatedAtRangeRule(80, 86400);
        RegionalReceiptRule item = RegionalReceiptRules.newRegionalReceiptRule("x", "y");
        item.setUpdatedAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

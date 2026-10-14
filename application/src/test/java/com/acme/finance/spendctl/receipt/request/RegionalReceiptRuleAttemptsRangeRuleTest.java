package com.acme.finance.spendctl.receipt.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalReceiptRuleAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        RegionalReceiptRuleAttemptsRangeRule rule = new RegionalReceiptRuleAttemptsRangeRule(255, 3600);
        RegionalReceiptRule item = RegionalReceiptRules.newRegionalReceiptRule("x", "y");
        item.setAttempts(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.spendctl.receipt.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryReceiptRuleTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        PrimaryReceiptRuleTenorDaysRangeRule rule = new PrimaryReceiptRuleTenorDaysRangeRule(32, 64);
        PrimaryReceiptRule item = PrimaryReceiptRules.newPrimaryReceiptRule("x", "y");
        item.setTenorDays(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

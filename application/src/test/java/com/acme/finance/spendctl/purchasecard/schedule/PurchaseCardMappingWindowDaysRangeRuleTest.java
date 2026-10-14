package com.acme.finance.spendctl.purchasecard.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardMappingWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        PurchaseCardMappingWindowDaysRangeRule rule = new PurchaseCardMappingWindowDaysRangeRule(32, 255);
        PurchaseCardMapping item = PurchaseCardMappings.newPurchaseCardMapping("x", "y");
        item.setWindowDays(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

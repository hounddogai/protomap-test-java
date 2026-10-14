package com.acme.finance.spendctl.purchasecard.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardMappingLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        PurchaseCardMappingLabelLengthRule rule = new PurchaseCardMappingLabelLengthRule(16);
        PurchaseCardMapping item = PurchaseCardMappings.newPurchaseCardMapping("x", "y");
        item.setLabel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

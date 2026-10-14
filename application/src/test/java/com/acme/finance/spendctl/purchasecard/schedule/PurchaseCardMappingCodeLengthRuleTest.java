package com.acme.finance.spendctl.purchasecard.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardMappingCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PurchaseCardMappingCodeLengthRule rule = new PurchaseCardMappingCodeLengthRule(3600);
        PurchaseCardMapping item = PurchaseCardMappings.newPurchaseCardMapping("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

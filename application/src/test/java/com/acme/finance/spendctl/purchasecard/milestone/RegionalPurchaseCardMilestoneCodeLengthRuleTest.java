package com.acme.finance.spendctl.purchasecard.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalPurchaseCardMilestoneCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RegionalPurchaseCardMilestoneCodeLengthRule rule = new RegionalPurchaseCardMilestoneCodeLengthRule(32);
        RegionalPurchaseCardMilestone item = RegionalPurchaseCardMilestones.newRegionalPurchaseCardMilestone("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

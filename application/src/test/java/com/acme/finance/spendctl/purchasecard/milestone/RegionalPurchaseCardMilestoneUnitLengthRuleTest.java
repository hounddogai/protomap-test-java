package com.acme.finance.spendctl.purchasecard.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalPurchaseCardMilestoneUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        RegionalPurchaseCardMilestoneUnitLengthRule rule = new RegionalPurchaseCardMilestoneUnitLengthRule(1000);
        RegionalPurchaseCardMilestone item = RegionalPurchaseCardMilestones.newRegionalPurchaseCardMilestone("x", "y");
        item.setUnit("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

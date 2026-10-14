package com.acme.finance.spendctl.purchasecard.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalPurchaseCardMilestoneRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RegionalPurchaseCardMilestoneRequiredCodeRule rule = new RegionalPurchaseCardMilestoneRequiredCodeRule("regional purchase card milestone needs this field");
        RegionalPurchaseCardMilestone item = RegionalPurchaseCardMilestones.newRegionalPurchaseCardMilestone("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

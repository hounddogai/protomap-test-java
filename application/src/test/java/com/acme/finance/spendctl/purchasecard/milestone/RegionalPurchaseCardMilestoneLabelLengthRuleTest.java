package com.acme.finance.spendctl.purchasecard.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalPurchaseCardMilestoneLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        RegionalPurchaseCardMilestoneLabelLengthRule rule = new RegionalPurchaseCardMilestoneLabelLengthRule(80);
        RegionalPurchaseCardMilestone item = RegionalPurchaseCardMilestones.newRegionalPurchaseCardMilestone("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

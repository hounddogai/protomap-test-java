package com.acme.finance.investor.capitalcall.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalCapitalCallSlotRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        GlobalCapitalCallSlotRequiredReviewerRule rule = new GlobalCapitalCallSlotRequiredReviewerRule("global capital call slot needs an entry");
        GlobalCapitalCallSlot item = GlobalCapitalCallSlots.newGlobalCapitalCallSlot("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

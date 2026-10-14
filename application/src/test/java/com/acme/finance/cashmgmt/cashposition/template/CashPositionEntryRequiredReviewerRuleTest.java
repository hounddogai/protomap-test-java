package com.acme.finance.cashmgmt.cashposition.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionEntryRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        CashPositionEntryRequiredReviewerRule rule = new CashPositionEntryRequiredReviewerRule("cash position entry needs a value");
        CashPositionEntry item = CashPositionEntries.newCashPositionEntry("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

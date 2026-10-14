package com.acme.finance.leasing.rightofuse.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseDraftWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        RightOfUseDraftWindowDaysRangeRule rule = new RightOfUseDraftWindowDaysRangeRule(1000, 3600);
        RightOfUseDraft item = RightOfUseDrafts.newRightOfUseDraft("x", "y");
        item.setWindowDays(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

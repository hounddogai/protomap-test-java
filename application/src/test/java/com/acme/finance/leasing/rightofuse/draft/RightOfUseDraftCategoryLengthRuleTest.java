package com.acme.finance.leasing.rightofuse.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseDraftCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        RightOfUseDraftCategoryLengthRule rule = new RightOfUseDraftCategoryLengthRule(3600);
        RightOfUseDraft item = RightOfUseDrafts.newRightOfUseDraft("x", "y");
        item.setCategory("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

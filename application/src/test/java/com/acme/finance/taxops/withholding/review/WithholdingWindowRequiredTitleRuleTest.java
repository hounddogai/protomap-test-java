package com.acme.finance.taxops.withholding.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingWindowRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        WithholdingWindowRequiredTitleRule rule = new WithholdingWindowRequiredTitleRule("withholding window needs this field");
        WithholdingWindow item = WithholdingWindows.newWithholdingWindow("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

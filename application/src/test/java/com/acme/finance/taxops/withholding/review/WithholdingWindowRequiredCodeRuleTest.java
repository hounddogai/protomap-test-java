package com.acme.finance.taxops.withholding.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingWindowRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        WithholdingWindowRequiredCodeRule rule = new WithholdingWindowRequiredCodeRule("withholding window needs a value");
        WithholdingWindow item = WithholdingWindows.newWithholdingWindow("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

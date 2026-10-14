package com.acme.finance.credit.creditline.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryCreditLineWindowRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PrimaryCreditLineWindowRequiredNameRule rule = new PrimaryCreditLineWindowRequiredNameRule("primary credit line window needs a value");
        PrimaryCreditLineWindow item = PrimaryCreditLineWindows.newPrimaryCreditLineWindow("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

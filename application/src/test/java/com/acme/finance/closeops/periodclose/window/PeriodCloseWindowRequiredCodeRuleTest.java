package com.acme.finance.closeops.periodclose.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseWindowRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PeriodCloseWindowRequiredCodeRule rule = new PeriodCloseWindowRequiredCodeRule("period close window needs an entry");
        PeriodCloseWindow item = PeriodCloseWindows.newPeriodCloseWindow("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

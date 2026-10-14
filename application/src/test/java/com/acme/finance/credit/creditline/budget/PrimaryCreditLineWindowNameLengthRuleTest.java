package com.acme.finance.credit.creditline.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryCreditLineWindowNameLengthRuleTest {
    @Test
    void flagsALongName() {
        PrimaryCreditLineWindowNameLengthRule rule = new PrimaryCreditLineWindowNameLengthRule(80);
        PrimaryCreditLineWindow item = PrimaryCreditLineWindows.newPrimaryCreditLineWindow("x", "y");
        item.setName("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

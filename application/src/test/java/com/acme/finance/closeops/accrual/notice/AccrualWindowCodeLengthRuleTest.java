package com.acme.finance.closeops.accrual.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualWindowCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AccrualWindowCodeLengthRule rule = new AccrualWindowCodeLengthRule(16);
        AccrualWindow item = AccrualWindows.newAccrualWindow("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

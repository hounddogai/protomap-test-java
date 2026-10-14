package com.acme.finance.closeops.accrual.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualAccrualWindowCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ManualAccrualWindowCodeLengthRule rule = new ManualAccrualWindowCodeLengthRule(64);
        ManualAccrualWindow item = ManualAccrualWindows.newManualAccrualWindow("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

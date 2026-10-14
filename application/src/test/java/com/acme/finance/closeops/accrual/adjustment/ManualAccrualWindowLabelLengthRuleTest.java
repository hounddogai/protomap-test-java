package com.acme.finance.closeops.accrual.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualAccrualWindowLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ManualAccrualWindowLabelLengthRule rule = new ManualAccrualWindowLabelLengthRule(64);
        ManualAccrualWindow item = ManualAccrualWindows.newManualAccrualWindow("x", "y");
        item.setLabel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

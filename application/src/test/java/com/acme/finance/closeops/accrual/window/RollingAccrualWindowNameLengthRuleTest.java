package com.acme.finance.closeops.accrual.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingAccrualWindowNameLengthRuleTest {
    @Test
    void flagsALongName() {
        RollingAccrualWindowNameLengthRule rule = new RollingAccrualWindowNameLengthRule(120);
        RollingAccrualWindow item = RollingAccrualWindows.newRollingAccrualWindow("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

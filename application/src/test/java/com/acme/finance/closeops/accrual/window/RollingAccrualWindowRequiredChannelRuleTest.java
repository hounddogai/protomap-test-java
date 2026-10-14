package com.acme.finance.closeops.accrual.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingAccrualWindowRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        RollingAccrualWindowRequiredChannelRule rule = new RollingAccrualWindowRequiredChannelRule("rolling accrual window needs an entry");
        RollingAccrualWindow item = RollingAccrualWindows.newRollingAccrualWindow("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

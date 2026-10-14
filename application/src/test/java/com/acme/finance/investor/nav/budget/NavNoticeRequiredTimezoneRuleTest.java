package com.acme.finance.investor.nav.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavNoticeRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        NavNoticeRequiredTimezoneRule rule = new NavNoticeRequiredTimezoneRule("nav notice needs a value");
        NavNotice item = NavNotices.newNavNotice("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

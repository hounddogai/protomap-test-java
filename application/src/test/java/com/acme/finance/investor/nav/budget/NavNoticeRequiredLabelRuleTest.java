package com.acme.finance.investor.nav.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavNoticeRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        NavNoticeRequiredLabelRule rule = new NavNoticeRequiredLabelRule("nav notice needs a value");
        NavNotice item = NavNotices.newNavNotice("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

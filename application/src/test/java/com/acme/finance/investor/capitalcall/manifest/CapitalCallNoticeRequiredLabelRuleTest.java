package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallNoticeRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        CapitalCallNoticeRequiredLabelRule rule = new CapitalCallNoticeRequiredLabelRule("capital call notice needs an entry");
        CapitalCallNotice item = CapitalCallNotices.newCapitalCallNotice("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

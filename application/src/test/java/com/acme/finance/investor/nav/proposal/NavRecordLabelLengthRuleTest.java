package com.acme.finance.investor.nav.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavRecordLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        NavRecordLabelLengthRule rule = new NavRecordLabelLengthRule(64);
        NavRecord item = NavRecords.newNavRecord("x", "y");
        item.setLabel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

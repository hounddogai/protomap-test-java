package com.acme.finance.investor.nav.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavRecordRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        NavRecordRequiredCodeRule rule = new NavRecordRequiredCodeRule("nav record needs an entry");
        NavRecord item = NavRecords.newNavRecord("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

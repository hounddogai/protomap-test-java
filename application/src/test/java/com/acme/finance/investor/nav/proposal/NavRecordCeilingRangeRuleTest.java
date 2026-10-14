package com.acme.finance.investor.nav.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavRecordCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        NavRecordCeilingRangeRule rule = new NavRecordCeilingRangeRule(4.1, 2234.4);
        NavRecord item = NavRecords.newNavRecord("x", "y");
        item.setCeiling(2235.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

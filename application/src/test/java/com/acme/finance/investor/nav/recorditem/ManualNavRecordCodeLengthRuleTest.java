package com.acme.finance.investor.nav.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualNavRecordCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ManualNavRecordCodeLengthRule rule = new ManualNavRecordCodeLengthRule(120);
        ManualNavRecord item = ManualNavRecords.newManualNavRecord("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

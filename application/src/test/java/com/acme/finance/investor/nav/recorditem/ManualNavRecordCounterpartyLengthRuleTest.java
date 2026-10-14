package com.acme.finance.investor.nav.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualNavRecordCounterpartyLengthRuleTest {
    @Test
    void flagsALongCounterparty() {
        ManualNavRecordCounterpartyLengthRule rule = new ManualNavRecordCounterpartyLengthRule(64);
        ManualNavRecord item = ManualNavRecords.newManualNavRecord("x", "y");
        item.setCounterparty("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCounterparty("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

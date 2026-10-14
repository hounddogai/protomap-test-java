package com.acme.finance.credit.covenant.covenantrecord;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualCovenantRecordTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        ManualCovenantRecordTitleLengthRule rule = new ManualCovenantRecordTitleLengthRule(64);
        ManualCovenantRecord item = ManualCovenantRecords.newManualCovenantRecord("x", "y");
        item.setTitle("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

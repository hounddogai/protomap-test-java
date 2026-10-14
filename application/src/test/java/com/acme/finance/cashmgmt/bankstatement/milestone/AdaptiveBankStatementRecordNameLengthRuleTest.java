package com.acme.finance.cashmgmt.bankstatement.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveBankStatementRecordNameLengthRuleTest {
    @Test
    void flagsALongName() {
        AdaptiveBankStatementRecordNameLengthRule rule = new AdaptiveBankStatementRecordNameLengthRule(3600);
        AdaptiveBankStatementRecord item = AdaptiveBankStatementRecords.newAdaptiveBankStatementRecord("x", "y");
        item.setName("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

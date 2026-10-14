package com.acme.finance.cashmgmt.bankstatement.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveBankStatementRecordRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        AdaptiveBankStatementRecordRequiredNameRule rule = new AdaptiveBankStatementRecordRequiredNameRule("adaptive bank statement record needs an entry");
        AdaptiveBankStatementRecord item = AdaptiveBankStatementRecords.newAdaptiveBankStatementRecord("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

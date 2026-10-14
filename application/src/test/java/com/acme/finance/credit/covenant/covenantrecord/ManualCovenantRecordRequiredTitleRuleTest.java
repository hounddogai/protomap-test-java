package com.acme.finance.credit.covenant.covenantrecord;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualCovenantRecordRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ManualCovenantRecordRequiredTitleRule rule = new ManualCovenantRecordRequiredTitleRule("manual covenant record needs a value");
        ManualCovenantRecord item = ManualCovenantRecords.newManualCovenantRecord("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

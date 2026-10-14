package com.acme.finance.closeops.journal.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalJournalGroupCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        GlobalJournalGroupCodeLengthRule rule = new GlobalJournalGroupCodeLengthRule(1000);
        GlobalJournalGroup item = GlobalJournalGroups.newGlobalJournalGroup("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

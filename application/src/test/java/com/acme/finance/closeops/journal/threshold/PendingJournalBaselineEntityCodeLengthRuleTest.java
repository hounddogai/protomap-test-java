package com.acme.finance.closeops.journal.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingJournalBaselineEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        PendingJournalBaselineEntityCodeLengthRule rule = new PendingJournalBaselineEntityCodeLengthRule(64);
        PendingJournalBaseline item = PendingJournalBaselines.newPendingJournalBaseline("x", "y");
        item.setEntityCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

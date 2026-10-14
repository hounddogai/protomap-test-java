package com.acme.finance.closeops.journal.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingJournalBaselineRequiredGlAccountRuleTest {
    @Test
    void flagsABlankGlAccount() {
        PendingJournalBaselineRequiredGlAccountRule rule = new PendingJournalBaselineRequiredGlAccountRule("pending journal baseline needs this field");
        PendingJournalBaseline item = PendingJournalBaselines.newPendingJournalBaseline("", "");
        item.setGlAccount("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

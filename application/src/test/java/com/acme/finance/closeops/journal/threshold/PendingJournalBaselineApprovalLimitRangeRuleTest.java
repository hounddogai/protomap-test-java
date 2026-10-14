package com.acme.finance.closeops.journal.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingJournalBaselineApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        PendingJournalBaselineApprovalLimitRangeRule rule = new PendingJournalBaselineApprovalLimitRangeRule(4.6, 4881.1);
        PendingJournalBaseline item = PendingJournalBaselines.newPendingJournalBaseline("x", "y");
        item.setApprovalLimit(4882.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

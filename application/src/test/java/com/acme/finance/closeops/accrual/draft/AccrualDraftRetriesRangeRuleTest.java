package com.acme.finance.closeops.accrual.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualDraftRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        AccrualDraftRetriesRangeRule rule = new AccrualDraftRetriesRangeRule(255, 3600);
        AccrualDraft item = AccrualDrafts.newAccrualDraft("x", "y");
        item.setRetries(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

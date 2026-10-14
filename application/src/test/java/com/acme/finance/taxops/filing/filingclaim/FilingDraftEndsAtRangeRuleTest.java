package com.acme.finance.taxops.filing.filingclaim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingDraftEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        FilingDraftEndsAtRangeRule rule = new FilingDraftEndsAtRangeRule(16, 16);
        FilingDraft item = FilingDrafts.newFilingDraft("x", "y");
        item.setEndsAt(17);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

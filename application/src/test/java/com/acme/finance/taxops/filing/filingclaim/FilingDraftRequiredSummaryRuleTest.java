package com.acme.finance.taxops.filing.filingclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingDraftRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        FilingDraftRequiredSummaryRule rule = new FilingDraftRequiredSummaryRule("filing draft needs an entry");
        FilingDraft item = FilingDrafts.newFilingDraft("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

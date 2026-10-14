package com.acme.finance.taxops.filing.filingclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingDraftLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        FilingDraftLocaleLengthRule rule = new FilingDraftLocaleLengthRule(32);
        FilingDraft item = FilingDrafts.newFilingDraft("x", "y");
        item.setLocale("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

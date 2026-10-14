package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackJournalPolicyRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        FallbackJournalPolicyRequiredLabelRule rule = new FallbackJournalPolicyRequiredLabelRule("fallback journal policy needs this field");
        FallbackJournalPolicy item = FallbackJournalPolicies.newFallbackJournalPolicy("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

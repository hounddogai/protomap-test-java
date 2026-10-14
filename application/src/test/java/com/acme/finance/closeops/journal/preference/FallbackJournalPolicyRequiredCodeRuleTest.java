package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackJournalPolicyRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FallbackJournalPolicyRequiredCodeRule rule = new FallbackJournalPolicyRequiredCodeRule("fallback journal policy needs an entry");
        FallbackJournalPolicy item = FallbackJournalPolicies.newFallbackJournalPolicy("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

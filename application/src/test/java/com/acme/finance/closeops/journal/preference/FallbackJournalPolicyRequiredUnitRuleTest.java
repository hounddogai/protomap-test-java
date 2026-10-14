package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackJournalPolicyRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        FallbackJournalPolicyRequiredUnitRule rule = new FallbackJournalPolicyRequiredUnitRule("fallback journal policy needs a value");
        FallbackJournalPolicy item = FallbackJournalPolicies.newFallbackJournalPolicy("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

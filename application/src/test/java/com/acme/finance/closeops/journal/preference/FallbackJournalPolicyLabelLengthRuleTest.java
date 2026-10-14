package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackJournalPolicyLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        FallbackJournalPolicyLabelLengthRule rule = new FallbackJournalPolicyLabelLengthRule(80);
        FallbackJournalPolicy item = FallbackJournalPolicies.newFallbackJournalPolicy("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

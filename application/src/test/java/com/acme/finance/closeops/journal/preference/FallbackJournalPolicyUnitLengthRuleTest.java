package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackJournalPolicyUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        FallbackJournalPolicyUnitLengthRule rule = new FallbackJournalPolicyUnitLengthRule(16);
        FallbackJournalPolicy item = FallbackJournalPolicies.newFallbackJournalPolicy("x", "y");
        item.setUnit("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

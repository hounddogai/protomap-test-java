package com.acme.finance.closeops.journal.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalAllocationCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        JournalAllocationCountryLengthRule rule = new JournalAllocationCountryLengthRule(64);
        JournalAllocation item = JournalAllocations.newJournalAllocation("x", "y");
        item.setCountry("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

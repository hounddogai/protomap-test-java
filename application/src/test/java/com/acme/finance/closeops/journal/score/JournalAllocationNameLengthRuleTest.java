package com.acme.finance.closeops.journal.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalAllocationNameLengthRuleTest {
    @Test
    void flagsALongName() {
        JournalAllocationNameLengthRule rule = new JournalAllocationNameLengthRule(64);
        JournalAllocation item = JournalAllocations.newJournalAllocation("x", "y");
        item.setName("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

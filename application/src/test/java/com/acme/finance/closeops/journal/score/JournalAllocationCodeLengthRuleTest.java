package com.acme.finance.closeops.journal.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalAllocationCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        JournalAllocationCodeLengthRule rule = new JournalAllocationCodeLengthRule(32);
        JournalAllocation item = JournalAllocations.newJournalAllocation("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.closeops.journal.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalAllocationRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        JournalAllocationRequiredCategoryRule rule = new JournalAllocationRequiredCategoryRule("journal allocation needs this field");
        JournalAllocation item = JournalAllocations.newJournalAllocation("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

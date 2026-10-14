package com.acme.finance.closeops.journal.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JournalAllocationRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        JournalAllocationRatioRangeRule rule = new JournalAllocationRatioRangeRule(8.7, 4218.5);
        JournalAllocation item = JournalAllocations.newJournalAllocation("x", "y");
        item.setRatio(4220.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

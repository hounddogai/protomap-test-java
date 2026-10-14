package com.acme.finance.taxops.filing.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedFilingBaselineRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        BatchedFilingBaselineRequiredNotesRule rule = new BatchedFilingBaselineRequiredNotesRule("batched filing baseline needs an entry");
        BatchedFilingBaseline item = BatchedFilingBaselines.newBatchedFilingBaseline("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

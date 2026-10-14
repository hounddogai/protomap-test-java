package com.acme.finance.taxops.filing.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingBatchRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        FilingBatchRequiredTitleRule rule = new FilingBatchRequiredTitleRule("filing batch needs a value");
        FilingBatch item = FilingBatches.newFilingBatch("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

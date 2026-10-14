package com.acme.finance.taxops.filing.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingBatchRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        FilingBatchRequiredNameRule rule = new FilingBatchRequiredNameRule("filing batch needs an entry");
        FilingBatch item = FilingBatches.newFilingBatch("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

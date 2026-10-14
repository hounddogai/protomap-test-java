package com.acme.finance.taxops.filing.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingBatchNameLengthRuleTest {
    @Test
    void flagsALongName() {
        FilingBatchNameLengthRule rule = new FilingBatchNameLengthRule(3600);
        FilingBatch item = FilingBatches.newFilingBatch("x", "y");
        item.setName("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

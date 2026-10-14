package com.acme.finance.taxops.filing.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingBatchCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FilingBatchCodeLengthRule rule = new FilingBatchCodeLengthRule(1000);
        FilingBatch item = FilingBatches.newFilingBatch("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

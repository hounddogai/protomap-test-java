package com.acme.finance.taxops.taxreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedTaxReturnBatchLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        CappedTaxReturnBatchLabelLengthRule rule = new CappedTaxReturnBatchLabelLengthRule(16);
        CappedTaxReturnBatch item = CappedTaxReturnBatches.newCappedTaxReturnBatch("x", "y");
        item.setLabel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

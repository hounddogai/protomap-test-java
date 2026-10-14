package com.acme.finance.taxops.taxreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedTaxReturnBatchRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        CappedTaxReturnBatchRequiredLabelRule rule = new CappedTaxReturnBatchRequiredLabelRule("capped tax return batch needs this field");
        CappedTaxReturnBatch item = CappedTaxReturnBatches.newCappedTaxReturnBatch("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

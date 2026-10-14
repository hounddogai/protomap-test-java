package com.acme.finance.taxops.withholding.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingBatchRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        WithholdingBatchRequiredLabelRule rule = new WithholdingBatchRequiredLabelRule("withholding batch needs this field");
        WithholdingBatch item = WithholdingBatches.newWithholdingBatch("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.taxops.taxreturn.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedTaxReturnGroupRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        BatchedTaxReturnGroupRequiredLabelRule rule = new BatchedTaxReturnGroupRequiredLabelRule("batched tax return group needs a value");
        BatchedTaxReturnGroup item = BatchedTaxReturnGroups.newBatchedTaxReturnGroup("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

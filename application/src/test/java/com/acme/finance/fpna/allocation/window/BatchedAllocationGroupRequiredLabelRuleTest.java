package com.acme.finance.fpna.allocation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedAllocationGroupRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        BatchedAllocationGroupRequiredLabelRule rule = new BatchedAllocationGroupRequiredLabelRule("batched allocation group needs an entry");
        BatchedAllocationGroup item = BatchedAllocationGroups.newBatchedAllocationGroup("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.fpna.driver.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedDriverCycleRequiredGlAccountRuleTest {
    @Test
    void flagsABlankGlAccount() {
        BatchedDriverCycleRequiredGlAccountRule rule = new BatchedDriverCycleRequiredGlAccountRule("batched driver cycle needs a value");
        BatchedDriverCycle item = BatchedDriverCycles.newBatchedDriverCycle("", "");
        item.setGlAccount("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.credit.covenant.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantBatchRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        CovenantBatchRetriesRangeRule rule = new CovenantBatchRetriesRangeRule(80, 120);
        CovenantBatch item = CovenantBatches.newCovenantBatch("x", "y");
        item.setRetries(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.credit.creditline.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultCreditLineAssignmentBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        DefaultCreditLineAssignmentBatchSizeRangeRule rule = new DefaultCreditLineAssignmentBatchSizeRangeRule(64, 120);
        DefaultCreditLineAssignment item = DefaultCreditLineAssignments.newDefaultCreditLineAssignment("x", "y");
        item.setBatchSize(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

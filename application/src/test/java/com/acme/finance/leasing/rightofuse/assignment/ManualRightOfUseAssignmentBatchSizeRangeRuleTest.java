package com.acme.finance.leasing.rightofuse.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualRightOfUseAssignmentBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        ManualRightOfUseAssignmentBatchSizeRangeRule rule = new ManualRightOfUseAssignmentBatchSizeRangeRule(64, 255);
        ManualRightOfUseAssignment item = ManualRightOfUseAssignments.newManualRightOfUseAssignment("x", "y");
        item.setBatchSize(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

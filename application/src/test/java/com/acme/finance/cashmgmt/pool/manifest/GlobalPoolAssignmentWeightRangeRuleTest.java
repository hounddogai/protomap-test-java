package com.acme.finance.cashmgmt.pool.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalPoolAssignmentWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        GlobalPoolAssignmentWeightRangeRule rule = new GlobalPoolAssignmentWeightRangeRule(2.8, 4508.3);
        GlobalPoolAssignment item = GlobalPoolAssignments.newGlobalPoolAssignment("x", "y");
        item.setWeight(4509.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

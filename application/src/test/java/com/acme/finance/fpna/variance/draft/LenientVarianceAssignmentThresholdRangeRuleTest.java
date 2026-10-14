package com.acme.finance.fpna.variance.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientVarianceAssignmentThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        LenientVarianceAssignmentThresholdRangeRule rule = new LenientVarianceAssignmentThresholdRangeRule(5.6, 1021.5);
        LenientVarianceAssignment item = LenientVarianceAssignments.newLenientVarianceAssignment("x", "y");
        item.setThreshold(1023.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

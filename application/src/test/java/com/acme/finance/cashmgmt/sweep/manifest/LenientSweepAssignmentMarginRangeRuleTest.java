package com.acme.finance.cashmgmt.sweep.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientSweepAssignmentMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        LenientSweepAssignmentMarginRangeRule rule = new LenientSweepAssignmentMarginRangeRule(3.5, 4248.2);
        LenientSweepAssignment item = LenientSweepAssignments.newLenientSweepAssignment("x", "y");
        item.setMargin(4249.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.credit.exposure.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredExposureAssignmentMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        TieredExposureAssignmentMinimumRangeRule rule = new TieredExposureAssignmentMinimumRangeRule(4.0, 3771.4);
        TieredExposureAssignment item = TieredExposureAssignments.newTieredExposureAssignment("x", "y");
        item.setMinimum(3772.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.credit.exposure.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredExposureAssignmentTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        TieredExposureAssignmentTitleLengthRule rule = new TieredExposureAssignmentTitleLengthRule(32);
        TieredExposureAssignment item = TieredExposureAssignments.newTieredExposureAssignment("x", "y");
        item.setTitle("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

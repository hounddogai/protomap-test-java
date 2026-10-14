package com.acme.finance.credit.exposure.exposuresegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ExposureAssignmentLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ExposureAssignmentLabelLengthRule rule = new ExposureAssignmentLabelLengthRule(16);
        ExposureAssignment item = ExposureAssignments.newExposureAssignment("x", "y");
        item.setLabel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

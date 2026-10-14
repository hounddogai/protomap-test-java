package com.acme.finance.credit.exposure.exposuresegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ExposureAssignmentPhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        ExposureAssignmentPhoneLengthRule rule = new ExposureAssignmentPhoneLengthRule(120);
        ExposureAssignment item = ExposureAssignments.newExposureAssignment("x", "y");
        item.setPhone("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

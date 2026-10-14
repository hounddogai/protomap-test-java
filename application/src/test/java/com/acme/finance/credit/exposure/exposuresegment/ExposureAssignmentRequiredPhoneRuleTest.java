package com.acme.finance.credit.exposure.exposuresegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ExposureAssignmentRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        ExposureAssignmentRequiredPhoneRule rule = new ExposureAssignmentRequiredPhoneRule("exposure assignment needs an entry");
        ExposureAssignment item = ExposureAssignments.newExposureAssignment("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

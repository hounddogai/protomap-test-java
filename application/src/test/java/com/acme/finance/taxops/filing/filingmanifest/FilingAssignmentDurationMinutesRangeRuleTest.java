package com.acme.finance.taxops.filing.filingmanifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingAssignmentDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        FilingAssignmentDurationMinutesRangeRule rule = new FilingAssignmentDurationMinutesRangeRule(80, 1000);
        FilingAssignment item = FilingAssignments.newFilingAssignment("x", "y");
        item.setDurationMinutes(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

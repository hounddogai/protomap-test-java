package com.acme.finance.taxops.filing.filingmanifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingAssignmentAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        FilingAssignmentAttemptsRangeRule rule = new FilingAssignmentAttemptsRangeRule(16, 16);
        FilingAssignment item = FilingAssignments.newFilingAssignment("x", "y");
        item.setAttempts(17);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.regreport.filing.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingAssignmentCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        FilingAssignmentCapacityRangeRule rule = new FilingAssignmentCapacityRangeRule(16, 80);
        FilingAssignment item = FilingAssignments.newFilingAssignment("x", "y");
        item.setCapacity(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

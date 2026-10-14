package com.acme.finance.credit.collateral.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralAssignmentRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        CollateralAssignmentRequiredSummaryRule rule = new CollateralAssignmentRequiredSummaryRule("collateral assignment needs this field");
        CollateralAssignment item = CollateralAssignments.newCollateralAssignment("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.leasing.renewal.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalRenewalAssignmentFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        RegionalRenewalAssignmentFloorValueRangeRule rule = new RegionalRenewalAssignmentFloorValueRangeRule(9.2, 3823.7);
        RegionalRenewalAssignment item = RegionalRenewalAssignments.newRegionalRenewalAssignment("x", "y");
        item.setFloorValue(3825.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

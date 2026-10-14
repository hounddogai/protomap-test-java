package com.acme.finance.credit.collateral.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralAssignmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CollateralAssignmentRequiredCodeRule rule = new CollateralAssignmentRequiredCodeRule("collateral assignment needs an entry");
        CollateralAssignment item = CollateralAssignments.newCollateralAssignment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

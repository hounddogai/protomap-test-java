package com.acme.finance.closeops.accrual.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalAccrualAssignmentRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        GlobalAccrualAssignmentRateRangeRule rule = new GlobalAccrualAssignmentRateRangeRule(7.4, 143.5);
        GlobalAccrualAssignment item = GlobalAccrualAssignments.newGlobalAccrualAssignment("x", "y");
        item.setRate(145.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.closeops.accrual.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalAccrualAssignmentPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        GlobalAccrualAssignmentPrincipalRangeRule rule = new GlobalAccrualAssignmentPrincipalRangeRule(6.9, 3652.5);
        GlobalAccrualAssignment item = GlobalAccrualAssignments.newGlobalAccrualAssignment("x", "y");
        item.setPrincipal(3654.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

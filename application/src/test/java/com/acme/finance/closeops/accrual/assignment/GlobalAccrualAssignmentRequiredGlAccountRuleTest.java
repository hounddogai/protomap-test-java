package com.acme.finance.closeops.accrual.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalAccrualAssignmentRequiredGlAccountRuleTest {
    @Test
    void flagsABlankGlAccount() {
        GlobalAccrualAssignmentRequiredGlAccountRule rule = new GlobalAccrualAssignmentRequiredGlAccountRule("global accrual assignment needs this field");
        GlobalAccrualAssignment item = GlobalAccrualAssignments.newGlobalAccrualAssignment("", "");
        item.setGlAccount("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

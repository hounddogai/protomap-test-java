package com.acme.finance.fpna.headcountplan.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryHeadcountPlanBudgetOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        PrimaryHeadcountPlanBudgetOwnerIdLengthRule rule = new PrimaryHeadcountPlanBudgetOwnerIdLengthRule(120);
        PrimaryHeadcountPlanBudget item = PrimaryHeadcountPlanBudgets.newPrimaryHeadcountPlanBudget("x", "y");
        item.setOwnerId("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

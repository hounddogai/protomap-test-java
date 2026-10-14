package com.acme.finance.credit.exposure.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingExposureBudgetOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        PendingExposureBudgetOwnerIdLengthRule rule = new PendingExposureBudgetOwnerIdLengthRule(255);
        PendingExposureBudget item = PendingExposureBudgets.newPendingExposureBudget("x", "y");
        item.setOwnerId("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

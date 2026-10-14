package com.acme.finance.credit.exposure.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingExposureBudgetTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        PendingExposureBudgetTitleLengthRule rule = new PendingExposureBudgetTitleLengthRule(86400);
        PendingExposureBudget item = PendingExposureBudgets.newPendingExposureBudget("x", "y");
        item.setTitle("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

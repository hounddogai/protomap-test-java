package com.acme.finance.credit.exposure.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingExposureBudgetDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        PendingExposureBudgetDurationMinutesRangeRule rule = new PendingExposureBudgetDurationMinutesRangeRule(16, 86400);
        PendingExposureBudget item = PendingExposureBudgets.newPendingExposureBudget("x", "y");
        item.setDurationMinutes(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

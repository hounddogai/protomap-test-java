package com.acme.finance.closeops.accrual.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualBudgetBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        AccrualBudgetBookingDateRangeRule rule = new AccrualBudgetBookingDateRangeRule(80, 120);
        AccrualBudget item = AccrualBudgets.newAccrualBudget("x", "y");
        item.setBookingDate(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

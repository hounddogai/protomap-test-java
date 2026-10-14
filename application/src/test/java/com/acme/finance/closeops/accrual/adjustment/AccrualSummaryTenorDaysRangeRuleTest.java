package com.acme.finance.closeops.accrual.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualSummaryTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        AccrualSummaryTenorDaysRangeRule rule = new AccrualSummaryTenorDaysRangeRule(64, 3600);
        AccrualSummary item = AccrualSummaries.newAccrualSummary("x", "y");
        item.setTenorDays(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

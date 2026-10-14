package com.acme.finance.closeops.accrual.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictAccrualSummaryInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        StrictAccrualSummaryInterestRateRangeRule rule = new StrictAccrualSummaryInterestRateRangeRule(9.5, 964.8);
        StrictAccrualSummary item = StrictAccrualSummaries.newStrictAccrualSummary("x", "y");
        item.setInterestRate(966.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.fpna.allocation.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingAllocationSummaryTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        RollingAllocationSummaryTenorDaysRangeRule rule = new RollingAllocationSummaryTenorDaysRangeRule(80, 80);
        RollingAllocationSummary item = RollingAllocationSummaries.newRollingAllocationSummary("x", "y");
        item.setTenorDays(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

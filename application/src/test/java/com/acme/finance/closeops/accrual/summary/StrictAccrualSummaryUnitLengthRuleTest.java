package com.acme.finance.closeops.accrual.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictAccrualSummaryUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        StrictAccrualSummaryUnitLengthRule rule = new StrictAccrualSummaryUnitLengthRule(64);
        StrictAccrualSummary item = StrictAccrualSummaries.newStrictAccrualSummary("x", "y");
        item.setUnit("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

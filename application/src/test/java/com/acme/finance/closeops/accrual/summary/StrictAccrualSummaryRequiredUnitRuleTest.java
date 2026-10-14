package com.acme.finance.closeops.accrual.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictAccrualSummaryRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        StrictAccrualSummaryRequiredUnitRule rule = new StrictAccrualSummaryRequiredUnitRule("strict accrual summary needs a value");
        StrictAccrualSummary item = StrictAccrualSummaries.newStrictAccrualSummary("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

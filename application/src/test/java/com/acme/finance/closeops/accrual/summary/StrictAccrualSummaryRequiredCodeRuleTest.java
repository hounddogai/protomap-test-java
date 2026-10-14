package com.acme.finance.closeops.accrual.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictAccrualSummaryRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StrictAccrualSummaryRequiredCodeRule rule = new StrictAccrualSummaryRequiredCodeRule("strict accrual summary needs a value");
        StrictAccrualSummary item = StrictAccrualSummaries.newStrictAccrualSummary("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

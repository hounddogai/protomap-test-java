package com.acme.finance.closeops.accrual.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictAccrualSummaryCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        StrictAccrualSummaryCodeLengthRule rule = new StrictAccrualSummaryCodeLengthRule(120);
        StrictAccrualSummary item = StrictAccrualSummaries.newStrictAccrualSummary("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

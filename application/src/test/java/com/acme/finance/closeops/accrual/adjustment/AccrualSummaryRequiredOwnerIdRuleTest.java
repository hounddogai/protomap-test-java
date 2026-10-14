package com.acme.finance.closeops.accrual.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualSummaryRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        AccrualSummaryRequiredOwnerIdRule rule = new AccrualSummaryRequiredOwnerIdRule("accrual summary needs a value");
        AccrualSummary item = AccrualSummaries.newAccrualSummary("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

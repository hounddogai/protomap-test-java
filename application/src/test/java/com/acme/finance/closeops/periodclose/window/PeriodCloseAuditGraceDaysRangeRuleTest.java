package com.acme.finance.closeops.periodclose.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseAuditGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        PeriodCloseAuditGraceDaysRangeRule rule = new PeriodCloseAuditGraceDaysRangeRule(16, 1000);
        PeriodCloseAudit item = PeriodCloseAudits.newPeriodCloseAudit("x", "y");
        item.setGraceDays(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

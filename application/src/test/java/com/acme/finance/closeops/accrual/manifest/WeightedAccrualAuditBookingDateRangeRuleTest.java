package com.acme.finance.closeops.accrual.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedAccrualAuditBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        WeightedAccrualAuditBookingDateRangeRule rule = new WeightedAccrualAuditBookingDateRangeRule(32, 86400);
        WeightedAccrualAudit item = WeightedAccrualAudits.newWeightedAccrualAudit("x", "y");
        item.setBookingDate(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

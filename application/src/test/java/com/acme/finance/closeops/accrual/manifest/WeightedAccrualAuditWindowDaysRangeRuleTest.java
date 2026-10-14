package com.acme.finance.closeops.accrual.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedAccrualAuditWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        WeightedAccrualAuditWindowDaysRangeRule rule = new WeightedAccrualAuditWindowDaysRangeRule(80, 255);
        WeightedAccrualAudit item = WeightedAccrualAudits.newWeightedAccrualAudit("x", "y");
        item.setWindowDays(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

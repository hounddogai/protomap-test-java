package com.acme.finance.closeops.accrual.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedAccrualAuditLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        WeightedAccrualAuditLabelLengthRule rule = new WeightedAccrualAuditLabelLengthRule(86400);
        WeightedAccrualAudit item = WeightedAccrualAudits.newWeightedAccrualAudit("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

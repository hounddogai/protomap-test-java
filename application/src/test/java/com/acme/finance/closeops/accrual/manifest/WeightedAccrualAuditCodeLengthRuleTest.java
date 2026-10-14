package com.acme.finance.closeops.accrual.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedAccrualAuditCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        WeightedAccrualAuditCodeLengthRule rule = new WeightedAccrualAuditCodeLengthRule(255);
        WeightedAccrualAudit item = WeightedAccrualAudits.newWeightedAccrualAudit("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

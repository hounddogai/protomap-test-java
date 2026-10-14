package com.acme.finance.closeops.accrual.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedAccrualAuditRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        WeightedAccrualAuditRequiredLabelRule rule = new WeightedAccrualAuditRequiredLabelRule("weighted accrual audit needs a value");
        WeightedAccrualAudit item = WeightedAccrualAudits.newWeightedAccrualAudit("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

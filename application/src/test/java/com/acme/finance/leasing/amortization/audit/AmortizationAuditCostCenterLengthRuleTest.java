package com.acme.finance.leasing.amortization.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationAuditCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        AmortizationAuditCostCenterLengthRule rule = new AmortizationAuditCostCenterLengthRule(120);
        AmortizationAudit item = AmortizationAudits.newAmortizationAudit("x", "y");
        item.setCostCenter("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

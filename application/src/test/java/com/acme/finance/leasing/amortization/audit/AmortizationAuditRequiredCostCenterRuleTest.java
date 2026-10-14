package com.acme.finance.leasing.amortization.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationAuditRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        AmortizationAuditRequiredCostCenterRule rule = new AmortizationAuditRequiredCostCenterRule("amortization audit needs a value");
        AmortizationAudit item = AmortizationAudits.newAmortizationAudit("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

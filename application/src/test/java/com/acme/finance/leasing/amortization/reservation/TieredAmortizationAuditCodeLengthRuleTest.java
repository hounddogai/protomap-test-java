package com.acme.finance.leasing.amortization.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredAmortizationAuditCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TieredAmortizationAuditCodeLengthRule rule = new TieredAmortizationAuditCodeLengthRule(120);
        TieredAmortizationAudit item = TieredAmortizationAudits.newTieredAmortizationAudit("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

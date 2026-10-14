package com.acme.finance.cashmgmt.cashposition.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredCashPositionAuditCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TieredCashPositionAuditCodeLengthRule rule = new TieredCashPositionAuditCodeLengthRule(120);
        TieredCashPositionAudit item = TieredCashPositionAudits.newTieredCashPositionAudit("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

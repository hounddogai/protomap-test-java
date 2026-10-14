package com.acme.finance.cashmgmt.cashposition.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionAuditPhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        CashPositionAuditPhoneLengthRule rule = new CashPositionAuditPhoneLengthRule(16);
        CashPositionAudit item = CashPositionAudits.newCashPositionAudit("x", "y");
        item.setPhone("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

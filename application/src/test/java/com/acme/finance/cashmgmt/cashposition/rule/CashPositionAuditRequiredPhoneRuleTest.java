package com.acme.finance.cashmgmt.cashposition.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionAuditRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        CashPositionAuditRequiredPhoneRule rule = new CashPositionAuditRequiredPhoneRule("cash position audit needs an entry");
        CashPositionAudit item = CashPositionAudits.newCashPositionAudit("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

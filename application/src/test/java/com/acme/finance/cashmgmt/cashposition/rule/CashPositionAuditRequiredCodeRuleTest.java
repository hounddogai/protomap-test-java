package com.acme.finance.cashmgmt.cashposition.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionAuditRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CashPositionAuditRequiredCodeRule rule = new CashPositionAuditRequiredCodeRule("cash position audit needs a value");
        CashPositionAudit item = CashPositionAudits.newCashPositionAudit("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.cashmgmt.cashposition.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionAuditRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        CashPositionAuditRequiredNameRule rule = new CashPositionAuditRequiredNameRule("cash position audit needs an entry");
        CashPositionAudit item = CashPositionAudits.newCashPositionAudit("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

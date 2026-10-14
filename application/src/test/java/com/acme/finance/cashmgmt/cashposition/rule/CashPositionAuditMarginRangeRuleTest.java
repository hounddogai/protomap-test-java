package com.acme.finance.cashmgmt.cashposition.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionAuditMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        CashPositionAuditMarginRangeRule rule = new CashPositionAuditMarginRangeRule(1.3, 1537.6);
        CashPositionAudit item = CashPositionAudits.newCashPositionAudit("x", "y");
        item.setMargin(1539.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.cashmgmt.cashposition.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredCashPositionAuditTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        TieredCashPositionAuditTitleLengthRule rule = new TieredCashPositionAuditTitleLengthRule(120);
        TieredCashPositionAudit item = TieredCashPositionAudits.newTieredCashPositionAudit("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

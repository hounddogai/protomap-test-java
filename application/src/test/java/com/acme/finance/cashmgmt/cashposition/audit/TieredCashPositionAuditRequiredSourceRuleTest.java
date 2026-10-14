package com.acme.finance.cashmgmt.cashposition.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredCashPositionAuditRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        TieredCashPositionAuditRequiredSourceRule rule = new TieredCashPositionAuditRequiredSourceRule("tiered cash position audit needs this field");
        TieredCashPositionAudit item = TieredCashPositionAudits.newTieredCashPositionAudit("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.leasing.amortization.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredAmortizationAuditRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        TieredAmortizationAuditRequiredTitleRule rule = new TieredAmortizationAuditRequiredTitleRule("tiered amortization audit needs a value");
        TieredAmortizationAudit item = TieredAmortizationAudits.newTieredAmortizationAudit("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

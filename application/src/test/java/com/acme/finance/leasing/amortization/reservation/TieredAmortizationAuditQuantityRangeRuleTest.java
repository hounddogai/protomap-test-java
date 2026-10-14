package com.acme.finance.leasing.amortization.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredAmortizationAuditQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        TieredAmortizationAuditQuantityRangeRule rule = new TieredAmortizationAuditQuantityRangeRule(32, 86400);
        TieredAmortizationAudit item = TieredAmortizationAudits.newTieredAmortizationAudit("x", "y");
        item.setQuantity(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

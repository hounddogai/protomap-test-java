package com.acme.finance.leasing.amortization.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredAmortizationAuditDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        TieredAmortizationAuditDiscountRangeRule rule = new TieredAmortizationAuditDiscountRangeRule(6.9, 4754.4);
        TieredAmortizationAudit item = TieredAmortizationAudits.newTieredAmortizationAudit("x", "y");
        item.setDiscount(4755.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

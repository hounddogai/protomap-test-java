package com.acme.finance.revrec.deferral.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingDeferralAdjustmentRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        RollingDeferralAdjustmentRequiredInvoiceRefRule rule = new RollingDeferralAdjustmentRequiredInvoiceRefRule("rolling deferral adjustment needs this field");
        RollingDeferralAdjustment item = RollingDeferralAdjustments.newRollingDeferralAdjustment("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

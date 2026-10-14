package com.acme.finance.cashmgmt.cashposition.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientCashPositionTargetRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        LenientCashPositionTargetRequiredInvoiceRefRule rule = new LenientCashPositionTargetRequiredInvoiceRefRule("lenient cash position target needs a value");
        LenientCashPositionTarget item = LenientCashPositionTargets.newLenientCashPositionTarget("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

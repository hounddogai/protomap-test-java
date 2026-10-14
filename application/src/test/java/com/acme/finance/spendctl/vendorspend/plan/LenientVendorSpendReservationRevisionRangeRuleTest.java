package com.acme.finance.spendctl.vendorspend.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientVendorSpendReservationRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        LenientVendorSpendReservationRevisionRangeRule rule = new LenientVendorSpendReservationRevisionRangeRule(16, 1000);
        LenientVendorSpendReservation item = LenientVendorSpendReservations.newLenientVendorSpendReservation("x", "y");
        item.setRevision(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

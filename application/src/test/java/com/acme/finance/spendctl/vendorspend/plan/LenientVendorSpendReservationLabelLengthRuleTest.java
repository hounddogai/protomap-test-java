package com.acme.finance.spendctl.vendorspend.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientVendorSpendReservationLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        LenientVendorSpendReservationLabelLengthRule rule = new LenientVendorSpendReservationLabelLengthRule(64);
        LenientVendorSpendReservation item = LenientVendorSpendReservations.newLenientVendorSpendReservation("x", "y");
        item.setLabel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.spendctl.vendorspend.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientVendorSpendReservationCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LenientVendorSpendReservationCodeLengthRule rule = new LenientVendorSpendReservationCodeLengthRule(3600);
        LenientVendorSpendReservation item = LenientVendorSpendReservations.newLenientVendorSpendReservation("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.spendctl.vendorspend.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientVendorSpendReservationGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        LenientVendorSpendReservationGlAccountLengthRule rule = new LenientVendorSpendReservationGlAccountLengthRule(16);
        LenientVendorSpendReservation item = LenientVendorSpendReservations.newLenientVendorSpendReservation("x", "y");
        item.setGlAccount("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.spendctl.vendorspend.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendReservationRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        VendorSpendReservationRequiredCodeRule rule = new VendorSpendReservationRequiredCodeRule("vendor spend reservation needs this field");
        VendorSpendReservation item = VendorSpendReservations.newVendorSpendReservation("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

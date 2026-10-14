package com.acme.finance.spendctl.vendorspend.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendReservationRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        VendorSpendReservationRequiredLabelRule rule = new VendorSpendReservationRequiredLabelRule("vendor spend reservation needs an entry");
        VendorSpendReservation item = VendorSpendReservations.newVendorSpendReservation("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.spendctl.vendorspend.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientVendorSpendReservationRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        LenientVendorSpendReservationRequiredLabelRule rule = new LenientVendorSpendReservationRequiredLabelRule("lenient vendor spend reservation needs an entry");
        LenientVendorSpendReservation item = LenientVendorSpendReservations.newLenientVendorSpendReservation("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

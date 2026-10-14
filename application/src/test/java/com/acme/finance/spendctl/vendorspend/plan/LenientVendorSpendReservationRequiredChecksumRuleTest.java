package com.acme.finance.spendctl.vendorspend.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientVendorSpendReservationRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        LenientVendorSpendReservationRequiredChecksumRule rule = new LenientVendorSpendReservationRequiredChecksumRule(
                "lenient vendor spend reservation needs this field");
        LenientVendorSpendReservation item = LenientVendorSpendReservations.newLenientVendorSpendReservation("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

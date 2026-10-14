package com.acme.finance.revrec.deferral.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralReservationRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        DeferralReservationRequiredOwnerIdRule rule = new DeferralReservationRequiredOwnerIdRule("deferral reservation needs a value");
        DeferralReservation item = DeferralReservations.newDeferralReservation("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

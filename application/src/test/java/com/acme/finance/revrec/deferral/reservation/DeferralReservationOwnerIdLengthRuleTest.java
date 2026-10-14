package com.acme.finance.revrec.deferral.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralReservationOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        DeferralReservationOwnerIdLengthRule rule = new DeferralReservationOwnerIdLengthRule(120);
        DeferralReservation item = DeferralReservations.newDeferralReservation("x", "y");
        item.setOwnerId("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

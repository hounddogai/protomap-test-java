package com.acme.finance.revrec.contract.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientContractReservationLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        LenientContractReservationLocaleLengthRule rule = new LenientContractReservationLocaleLengthRule(64);
        LenientContractReservation item = LenientContractReservations.newLenientContractReservation("x", "y");
        item.setLocale("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

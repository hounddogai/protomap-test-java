package com.acme.finance.revrec.contract.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientContractReservationEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        LenientContractReservationEndsAtRangeRule rule = new LenientContractReservationEndsAtRangeRule(80, 86400);
        LenientContractReservation item = LenientContractReservations.newLenientContractReservation("x", "y");
        item.setEndsAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

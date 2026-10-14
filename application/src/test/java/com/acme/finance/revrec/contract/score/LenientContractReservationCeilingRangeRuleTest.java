package com.acme.finance.revrec.contract.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientContractReservationCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        LenientContractReservationCeilingRangeRule rule = new LenientContractReservationCeilingRangeRule(2.1, 2218.1);
        LenientContractReservation item = LenientContractReservations.newLenientContractReservation("x", "y");
        item.setCeiling(2219.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

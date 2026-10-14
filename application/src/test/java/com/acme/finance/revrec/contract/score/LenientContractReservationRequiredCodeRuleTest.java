package com.acme.finance.revrec.contract.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientContractReservationRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LenientContractReservationRequiredCodeRule rule = new LenientContractReservationRequiredCodeRule("lenient contract reservation needs an entry");
        LenientContractReservation item = LenientContractReservations.newLenientContractReservation("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

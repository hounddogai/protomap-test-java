package com.acme.finance.revrec.contract.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveContractReservationRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AdaptiveContractReservationRequiredCodeRule rule = new AdaptiveContractReservationRequiredCodeRule("adaptive contract reservation needs an entry");
        AdaptiveContractReservation item = AdaptiveContractReservations.newAdaptiveContractReservation("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.revrec.contract.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveContractReservationRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        AdaptiveContractReservationRequiredCountryRule rule = new AdaptiveContractReservationRequiredCountryRule("adaptive contract reservation needs a value");
        AdaptiveContractReservation item = AdaptiveContractReservations.newAdaptiveContractReservation("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

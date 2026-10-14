package com.acme.finance.regreport.attestation.attestationclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalAttestationReservationRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        SeasonalAttestationReservationRequiredNameRule rule = new SeasonalAttestationReservationRequiredNameRule("seasonal attestation reservation needs this field");
        SeasonalAttestationReservation item = SeasonalAttestationReservations.newSeasonalAttestationReservation("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.regreport.attestation.attestationclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalAttestationReservationRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SeasonalAttestationReservationRequiredCodeRule rule = new SeasonalAttestationReservationRequiredCodeRule("seasonal attestation reservation needs this field");
        SeasonalAttestationReservation item = SeasonalAttestationReservations.newSeasonalAttestationReservation("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

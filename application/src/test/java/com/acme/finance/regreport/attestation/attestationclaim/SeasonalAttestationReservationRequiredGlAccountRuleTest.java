package com.acme.finance.regreport.attestation.attestationclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalAttestationReservationRequiredGlAccountRuleTest {
    @Test
    void flagsABlankGlAccount() {
        SeasonalAttestationReservationRequiredGlAccountRule rule = new SeasonalAttestationReservationRequiredGlAccountRule(
                "seasonal attestation reservation needs a value");
        SeasonalAttestationReservation item = SeasonalAttestationReservations.newSeasonalAttestationReservation("", "");
        item.setGlAccount("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.regreport.attestation.attestationclaim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalAttestationReservationDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        SeasonalAttestationReservationDurationMinutesRangeRule rule = new SeasonalAttestationReservationDurationMinutesRangeRule(16, 80);
        SeasonalAttestationReservation item = SeasonalAttestationReservations.newSeasonalAttestationReservation("x", "y");
        item.setDurationMinutes(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

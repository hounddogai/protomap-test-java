package com.acme.finance.regreport.attestation.attestationclaim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalAttestationReservationMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        SeasonalAttestationReservationMinimumRangeRule rule = new SeasonalAttestationReservationMinimumRangeRule(3.4, 1970.9);
        SeasonalAttestationReservation item = SeasonalAttestationReservations.newSeasonalAttestationReservation("x", "y");
        item.setMinimum(1972.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.regreport.attestation.attestationclaim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalAttestationReservationFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        SeasonalAttestationReservationFloorValueRangeRule rule = new SeasonalAttestationReservationFloorValueRangeRule(1.2, 686.3);
        SeasonalAttestationReservation item = SeasonalAttestationReservations.newSeasonalAttestationReservation("x", "y");
        item.setFloorValue(687.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

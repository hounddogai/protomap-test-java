package com.acme.finance.credit.exposure.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalExposureReservationCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        SeasonalExposureReservationCountryLengthRule rule = new SeasonalExposureReservationCountryLengthRule(32);
        SeasonalExposureReservation item = SeasonalExposureReservations.newSeasonalExposureReservation("x", "y");
        item.setCountry("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

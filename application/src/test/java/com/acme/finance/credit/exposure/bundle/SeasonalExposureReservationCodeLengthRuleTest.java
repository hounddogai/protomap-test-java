package com.acme.finance.credit.exposure.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalExposureReservationCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SeasonalExposureReservationCodeLengthRule rule = new SeasonalExposureReservationCodeLengthRule(1000);
        SeasonalExposureReservation item = SeasonalExposureReservations.newSeasonalExposureReservation("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

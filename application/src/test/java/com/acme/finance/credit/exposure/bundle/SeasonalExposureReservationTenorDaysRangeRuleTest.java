package com.acme.finance.credit.exposure.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalExposureReservationTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        SeasonalExposureReservationTenorDaysRangeRule rule = new SeasonalExposureReservationTenorDaysRangeRule(120, 1000);
        SeasonalExposureReservation item = SeasonalExposureReservations.newSeasonalExposureReservation("x", "y");
        item.setTenorDays(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

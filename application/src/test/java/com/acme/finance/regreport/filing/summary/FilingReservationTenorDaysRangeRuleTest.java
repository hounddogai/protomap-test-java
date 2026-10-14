package com.acme.finance.regreport.filing.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingReservationTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        FilingReservationTenorDaysRangeRule rule = new FilingReservationTenorDaysRangeRule(32, 255);
        FilingReservation item = FilingReservations.newFilingReservation("x", "y");
        item.setTenorDays(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

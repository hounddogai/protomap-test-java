package com.acme.finance.taxops.filing.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingReservationMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        FilingReservationMaximumRangeRule rule = new FilingReservationMaximumRangeRule(8.8, 3270.7);
        FilingReservation item = FilingReservations.newFilingReservation("x", "y");
        item.setMaximum(3272.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

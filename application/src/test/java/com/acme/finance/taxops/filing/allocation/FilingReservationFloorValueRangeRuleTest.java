package com.acme.finance.taxops.filing.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingReservationFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        FilingReservationFloorValueRangeRule rule = new FilingReservationFloorValueRangeRule(6.4, 4990.2);
        FilingReservation item = FilingReservations.newFilingReservation("x", "y");
        item.setFloorValue(4991.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

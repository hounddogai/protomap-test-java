package com.acme.finance.closeops.consolidation.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryConsolidationReservationFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        PrimaryConsolidationReservationFloorValueRangeRule rule = new PrimaryConsolidationReservationFloorValueRangeRule(6.4, 3545.3);
        PrimaryConsolidationReservation item = PrimaryConsolidationReservations.newPrimaryConsolidationReservation("x", "y");
        item.setFloorValue(3546.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

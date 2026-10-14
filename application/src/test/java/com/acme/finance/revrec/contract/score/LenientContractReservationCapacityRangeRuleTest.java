package com.acme.finance.revrec.contract.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientContractReservationCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        LenientContractReservationCapacityRangeRule rule = new LenientContractReservationCapacityRangeRule(64, 120);
        LenientContractReservation item = LenientContractReservations.newLenientContractReservation("x", "y");
        item.setCapacity(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

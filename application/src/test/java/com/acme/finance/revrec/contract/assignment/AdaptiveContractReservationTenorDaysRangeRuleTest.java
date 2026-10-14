package com.acme.finance.revrec.contract.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveContractReservationTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        AdaptiveContractReservationTenorDaysRangeRule rule = new AdaptiveContractReservationTenorDaysRangeRule(16, 120);
        AdaptiveContractReservation item = AdaptiveContractReservations.newAdaptiveContractReservation("x", "y");
        item.setTenorDays(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

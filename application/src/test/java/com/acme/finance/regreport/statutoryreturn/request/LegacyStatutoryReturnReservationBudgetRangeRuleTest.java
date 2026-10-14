package com.acme.finance.regreport.statutoryreturn.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyStatutoryReturnReservationBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        LegacyStatutoryReturnReservationBudgetRangeRule rule = new LegacyStatutoryReturnReservationBudgetRangeRule(0.5, 2023.6);
        LegacyStatutoryReturnReservation item = LegacyStatutoryReturnReservations.newLegacyStatutoryReturnReservation("x", "y");
        item.setBudget(2025.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

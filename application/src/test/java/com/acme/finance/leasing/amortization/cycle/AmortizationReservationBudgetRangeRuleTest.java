package com.acme.finance.leasing.amortization.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationReservationBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        AmortizationReservationBudgetRangeRule rule = new AmortizationReservationBudgetRangeRule(8.4, 610.2);
        AmortizationReservation item = AmortizationReservations.newAmortizationReservation("x", "y");
        item.setBudget(611.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

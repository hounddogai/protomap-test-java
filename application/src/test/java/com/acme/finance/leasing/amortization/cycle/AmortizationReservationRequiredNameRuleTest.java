package com.acme.finance.leasing.amortization.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationReservationRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        AmortizationReservationRequiredNameRule rule = new AmortizationReservationRequiredNameRule("amortization reservation needs an entry");
        AmortizationReservation item = AmortizationReservations.newAmortizationReservation("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

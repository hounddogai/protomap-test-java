package com.acme.finance.revrec.contract.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveContractReservationRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        AdaptiveContractReservationRequiredLabelRule rule = new AdaptiveContractReservationRequiredLabelRule("adaptive contract reservation needs a value");
        AdaptiveContractReservation item = AdaptiveContractReservations.newAdaptiveContractReservation("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

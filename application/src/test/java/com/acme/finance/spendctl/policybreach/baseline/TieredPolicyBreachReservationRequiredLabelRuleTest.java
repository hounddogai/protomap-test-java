package com.acme.finance.spendctl.policybreach.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredPolicyBreachReservationRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        TieredPolicyBreachReservationRequiredLabelRule rule = new TieredPolicyBreachReservationRequiredLabelRule("tiered policy breach reservation needs this field");
        TieredPolicyBreachReservation item = TieredPolicyBreachReservations.newTieredPolicyBreachReservation("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

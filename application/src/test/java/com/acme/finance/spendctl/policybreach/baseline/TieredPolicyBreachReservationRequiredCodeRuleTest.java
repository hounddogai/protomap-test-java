package com.acme.finance.spendctl.policybreach.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredPolicyBreachReservationRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TieredPolicyBreachReservationRequiredCodeRule rule = new TieredPolicyBreachReservationRequiredCodeRule("tiered policy breach reservation needs this field");
        TieredPolicyBreachReservation item = TieredPolicyBreachReservations.newTieredPolicyBreachReservation("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

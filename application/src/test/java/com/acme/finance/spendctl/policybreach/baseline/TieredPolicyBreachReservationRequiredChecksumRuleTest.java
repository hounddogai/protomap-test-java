package com.acme.finance.spendctl.policybreach.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredPolicyBreachReservationRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        TieredPolicyBreachReservationRequiredChecksumRule rule = new TieredPolicyBreachReservationRequiredChecksumRule("tiered policy breach reservation needs a value");
        TieredPolicyBreachReservation item = TieredPolicyBreachReservations.newTieredPolicyBreachReservation("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

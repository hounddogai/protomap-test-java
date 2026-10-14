package com.acme.finance.taxops.nexus.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusReservationUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        NexusReservationUnitLengthRule rule = new NexusReservationUnitLengthRule(80);
        NexusReservation item = NexusReservations.newNexusReservation("x", "y");
        item.setUnit("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

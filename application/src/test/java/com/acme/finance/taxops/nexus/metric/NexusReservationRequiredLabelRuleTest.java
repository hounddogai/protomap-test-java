package com.acme.finance.taxops.nexus.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusReservationRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        NexusReservationRequiredLabelRule rule = new NexusReservationRequiredLabelRule("nexus reservation needs a value");
        NexusReservation item = NexusReservations.newNexusReservation("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

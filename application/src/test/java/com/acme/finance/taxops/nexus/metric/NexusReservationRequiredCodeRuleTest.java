package com.acme.finance.taxops.nexus.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusReservationRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        NexusReservationRequiredCodeRule rule = new NexusReservationRequiredCodeRule("nexus reservation needs an entry");
        NexusReservation item = NexusReservations.newNexusReservation("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

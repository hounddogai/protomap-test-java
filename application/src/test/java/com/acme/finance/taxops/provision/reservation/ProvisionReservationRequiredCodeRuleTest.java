package com.acme.finance.taxops.provision.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionReservationRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ProvisionReservationRequiredCodeRule rule = new ProvisionReservationRequiredCodeRule("provision reservation needs an entry");
        ProvisionReservation item = ProvisionReservations.newProvisionReservation("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

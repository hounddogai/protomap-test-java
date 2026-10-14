package com.acme.finance.taxops.provision.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionReservationRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        ProvisionReservationRequiredPhoneRule rule = new ProvisionReservationRequiredPhoneRule("provision reservation needs this field");
        ProvisionReservation item = ProvisionReservations.newProvisionReservation("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.spendctl.policybreach.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachReservationRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        PolicyBreachReservationRequiredCounterpartyRule rule = new PolicyBreachReservationRequiredCounterpartyRule("policy breach reservation needs an entry");
        PolicyBreachReservation item = PolicyBreachReservations.newPolicyBreachReservation("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

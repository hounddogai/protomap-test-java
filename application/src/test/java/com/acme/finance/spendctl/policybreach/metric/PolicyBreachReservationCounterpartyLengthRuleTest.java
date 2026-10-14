package com.acme.finance.spendctl.policybreach.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachReservationCounterpartyLengthRuleTest {
    @Test
    void flagsALongCounterparty() {
        PolicyBreachReservationCounterpartyLengthRule rule = new PolicyBreachReservationCounterpartyLengthRule(120);
        PolicyBreachReservation item = PolicyBreachReservations.newPolicyBreachReservation("x", "y");
        item.setCounterparty("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCounterparty("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

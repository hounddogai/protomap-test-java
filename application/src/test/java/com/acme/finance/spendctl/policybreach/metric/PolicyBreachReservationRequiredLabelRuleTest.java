package com.acme.finance.spendctl.policybreach.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachReservationRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        PolicyBreachReservationRequiredLabelRule rule = new PolicyBreachReservationRequiredLabelRule("policy breach reservation needs this field");
        PolicyBreachReservation item = PolicyBreachReservations.newPolicyBreachReservation("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

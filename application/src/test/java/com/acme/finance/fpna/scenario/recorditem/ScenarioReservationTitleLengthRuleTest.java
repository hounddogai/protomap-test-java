package com.acme.finance.fpna.scenario.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioReservationTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        ScenarioReservationTitleLengthRule rule = new ScenarioReservationTitleLengthRule(16);
        ScenarioReservation item = ScenarioReservations.newScenarioReservation("x", "y");
        item.setTitle("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

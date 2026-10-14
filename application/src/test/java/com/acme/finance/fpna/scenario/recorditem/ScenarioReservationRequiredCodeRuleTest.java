package com.acme.finance.fpna.scenario.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioReservationRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ScenarioReservationRequiredCodeRule rule = new ScenarioReservationRequiredCodeRule("scenario reservation needs an entry");
        ScenarioReservation item = ScenarioReservations.newScenarioReservation("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

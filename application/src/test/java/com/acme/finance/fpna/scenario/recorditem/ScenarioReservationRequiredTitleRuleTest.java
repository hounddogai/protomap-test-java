package com.acme.finance.fpna.scenario.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioReservationRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ScenarioReservationRequiredTitleRule rule = new ScenarioReservationRequiredTitleRule("scenario reservation needs a value");
        ScenarioReservation item = ScenarioReservations.newScenarioReservation("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

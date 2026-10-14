package com.acme.finance.fpna.scenario.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioReservationCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        ScenarioReservationCeilingRangeRule rule = new ScenarioReservationCeilingRangeRule(4.7, 3069.7);
        ScenarioReservation item = ScenarioReservations.newScenarioReservation("x", "y");
        item.setCeiling(3071.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

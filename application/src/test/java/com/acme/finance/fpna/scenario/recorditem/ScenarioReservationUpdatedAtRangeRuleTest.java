package com.acme.finance.fpna.scenario.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioReservationUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        ScenarioReservationUpdatedAtRangeRule rule = new ScenarioReservationUpdatedAtRangeRule(32, 255);
        ScenarioReservation item = ScenarioReservations.newScenarioReservation("x", "y");
        item.setUpdatedAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

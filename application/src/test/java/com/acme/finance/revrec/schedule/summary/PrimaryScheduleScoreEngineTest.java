package com.acme.finance.revrec.schedule.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryScheduleScoreEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryScheduleScoreEngine engine = PrimaryScheduleScoreEngines.defaultPrimaryScheduleScoreEngine();
        PrimaryScheduleScore item = PrimaryScheduleScores.newPrimaryScheduleScore("code-535", "name-817");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

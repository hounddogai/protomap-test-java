package com.acme.finance.regreport.validation.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ValidationSnapshotEngine engine = ValidationSnapshotEngines.defaultValidationSnapshotEngine();
        ValidationSnapshot item = ValidationSnapshots.newValidationSnapshot("code-236", "title-346");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

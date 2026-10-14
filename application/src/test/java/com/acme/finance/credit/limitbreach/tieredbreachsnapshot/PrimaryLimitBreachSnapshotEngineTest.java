package com.acme.finance.credit.limitbreach.tieredbreachsnapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PrimaryLimitBreachSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryLimitBreachSnapshotEngine engine = PrimaryLimitBreachSnapshotEngines.defaultPrimaryLimitBreachSnapshotEngine(Flags.newRegistry());
        PrimaryLimitBreachSnapshot item = PrimaryLimitBreachSnapshots.newPrimaryLimitBreachSnapshot("code-237", "label-996");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

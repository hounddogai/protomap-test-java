package com.acme.finance.credit.exposure.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ExposureSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ExposureSnapshotEngine engine = ExposureSnapshotEngines.defaultExposureSnapshotEngine(Flags.newRegistry());
        ExposureSnapshot item = ExposureSnapshots.newExposureSnapshot("code-545", "name-533");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

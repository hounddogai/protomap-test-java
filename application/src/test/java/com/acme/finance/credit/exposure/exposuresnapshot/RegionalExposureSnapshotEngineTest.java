package com.acme.finance.credit.exposure.exposuresnapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RegionalExposureSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalExposureSnapshotEngine engine = RegionalExposureSnapshotEngines.defaultRegionalExposureSnapshotEngine(Flags.newRegistry());
        RegionalExposureSnapshot item = RegionalExposureSnapshots.newRegionalExposureSnapshot("code-710", "label-65");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

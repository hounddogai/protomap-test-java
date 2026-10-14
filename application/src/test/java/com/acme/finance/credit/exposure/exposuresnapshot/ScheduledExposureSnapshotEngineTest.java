package com.acme.finance.credit.exposure.exposuresnapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduledExposureSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledExposureSnapshotEngine engine = ScheduledExposureSnapshotEngines.defaultScheduledExposureSnapshotEngine(Flags.newRegistry());
        ScheduledExposureSnapshot item = ScheduledExposureSnapshots.newScheduledExposureSnapshot("code-810", "title-226");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

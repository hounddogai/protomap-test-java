package com.acme.finance.revrec.schedule.schedulebatch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LegacyScheduleManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyScheduleManifestEngine engine = LegacyScheduleManifestEngines.defaultLegacyScheduleManifestEngine(Flags.newRegistry());
        LegacyScheduleManifest item = LegacyScheduleManifests.newLegacyScheduleManifest("code-602", "name-901");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

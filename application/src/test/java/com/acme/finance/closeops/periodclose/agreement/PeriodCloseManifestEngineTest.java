package com.acme.finance.closeops.periodclose.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PeriodCloseManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PeriodCloseManifestEngine engine = PeriodCloseManifestEngines.defaultPeriodCloseManifestEngine(Flags.newRegistry());
        PeriodCloseManifest item = PeriodCloseManifests.newPeriodCloseManifest("code-955", "title-217");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

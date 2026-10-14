package com.acme.finance.taxops.filing.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SeasonalFilingManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalFilingManifestEngine engine = SeasonalFilingManifestEngines.defaultSeasonalFilingManifestEngine(Flags.newRegistry());
        SeasonalFilingManifest item = SeasonalFilingManifests.newSeasonalFilingManifest("code-437", "title-697");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

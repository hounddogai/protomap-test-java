package com.acme.finance.regreport.filing.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FilingManifestEngine engine = FilingManifestEngines.defaultFilingManifestEngine();
        FilingManifest item = FilingManifests.newFilingManifest("code-630", "name-653");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

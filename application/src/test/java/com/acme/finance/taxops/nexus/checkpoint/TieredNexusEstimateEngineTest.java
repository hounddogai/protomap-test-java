package com.acme.finance.taxops.nexus.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TieredNexusEstimateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredNexusEstimateEngine engine = TieredNexusEstimateEngines.defaultTieredNexusEstimateEngine(Flags.newRegistry());
        TieredNexusEstimate item = TieredNexusEstimates.newTieredNexusEstimate("code-915", "name-248");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

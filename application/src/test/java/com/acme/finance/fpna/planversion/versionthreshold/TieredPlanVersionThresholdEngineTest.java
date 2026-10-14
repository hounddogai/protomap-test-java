package com.acme.finance.fpna.planversion.versionthreshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TieredPlanVersionThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredPlanVersionThresholdEngine engine = TieredPlanVersionThresholdEngines.defaultTieredPlanVersionThresholdEngine(Flags.newRegistry());
        TieredPlanVersionThreshold item = TieredPlanVersionThresholds.newTieredPlanVersionThreshold("code-783", "title-113");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

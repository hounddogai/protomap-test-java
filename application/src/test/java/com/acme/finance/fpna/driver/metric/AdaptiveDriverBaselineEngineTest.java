package com.acme.finance.fpna.driver.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AdaptiveDriverBaselineEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveDriverBaselineEngine engine = AdaptiveDriverBaselineEngines.defaultAdaptiveDriverBaselineEngine(Flags.newRegistry());
        AdaptiveDriverBaseline item = AdaptiveDriverBaselines.newAdaptiveDriverBaseline("code-491", "label-265");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

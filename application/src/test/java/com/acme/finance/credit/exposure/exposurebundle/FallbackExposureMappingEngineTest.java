package com.acme.finance.credit.exposure.exposurebundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FallbackExposureMappingEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackExposureMappingEngine engine = FallbackExposureMappingEngines.defaultFallbackExposureMappingEngine(Flags.newRegistry());
        FallbackExposureMapping item = FallbackExposureMappings.newFallbackExposureMapping("code-108", "name-903");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

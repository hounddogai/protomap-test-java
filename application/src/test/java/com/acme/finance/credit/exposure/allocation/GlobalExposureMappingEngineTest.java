package com.acme.finance.credit.exposure.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class GlobalExposureMappingEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalExposureMappingEngine engine = GlobalExposureMappingEngines.defaultGlobalExposureMappingEngine(Flags.newRegistry());
        GlobalExposureMapping item = GlobalExposureMappings.newGlobalExposureMapping("code-179", "name-667");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

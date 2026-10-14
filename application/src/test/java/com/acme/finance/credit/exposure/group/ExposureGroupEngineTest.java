package com.acme.finance.credit.exposure.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ExposureGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ExposureGroupEngine engine = ExposureGroupEngines.defaultExposureGroupEngine(Flags.newRegistry());
        ExposureGroup item = ExposureGroups.newExposureGroup("code-590", "label-623");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

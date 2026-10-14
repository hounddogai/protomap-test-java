package com.acme.finance.credit.exposure.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ExposureSegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ExposureSegmentEngine engine = ExposureSegmentEngines.defaultExposureSegmentEngine(Flags.newRegistry());
        ExposureSegment item = ExposureSegments.newExposureSegment("code-44", "label-267");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

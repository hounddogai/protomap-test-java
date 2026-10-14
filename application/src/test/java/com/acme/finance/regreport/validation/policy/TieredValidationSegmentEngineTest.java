package com.acme.finance.regreport.validation.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TieredValidationSegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredValidationSegmentEngine engine = TieredValidationSegmentEngines.defaultTieredValidationSegmentEngine(Flags.newRegistry());
        TieredValidationSegment item = TieredValidationSegments.newTieredValidationSegment("code-805", "name-592");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

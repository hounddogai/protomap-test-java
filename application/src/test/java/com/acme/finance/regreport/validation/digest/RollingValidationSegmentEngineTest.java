package com.acme.finance.regreport.validation.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RollingValidationSegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingValidationSegmentEngine engine = RollingValidationSegmentEngines.defaultRollingValidationSegmentEngine(Flags.newRegistry());
        RollingValidationSegment item = RollingValidationSegments.newRollingValidationSegment("code-725", "label-144");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

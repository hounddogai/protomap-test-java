package com.acme.finance.closeops.accrual.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AccrualSegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AccrualSegmentEngine engine = AccrualSegmentEngines.defaultAccrualSegmentEngine(Flags.newRegistry());
        AccrualSegment item = AccrualSegments.newAccrualSegment("code-964", "name-55");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

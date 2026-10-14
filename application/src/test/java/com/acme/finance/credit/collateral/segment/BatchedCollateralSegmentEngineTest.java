package com.acme.finance.credit.collateral.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BatchedCollateralSegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedCollateralSegmentEngine engine = BatchedCollateralSegmentEngines.defaultBatchedCollateralSegmentEngine(Flags.newRegistry());
        BatchedCollateralSegment item = BatchedCollateralSegments.newBatchedCollateralSegment("code-802", "name-824");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

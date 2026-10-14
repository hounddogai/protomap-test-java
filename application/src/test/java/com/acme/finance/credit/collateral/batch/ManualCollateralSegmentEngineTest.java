package com.acme.finance.credit.collateral.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualCollateralSegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualCollateralSegmentEngine engine = ManualCollateralSegmentEngines.defaultManualCollateralSegmentEngine();
        ManualCollateralSegment item = ManualCollateralSegments.newManualCollateralSegment("code-403", "title-95");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

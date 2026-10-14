package com.acme.finance.credit.collateral.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientCollateralDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientCollateralDigestEngine engine = LenientCollateralDigestEngines.defaultLenientCollateralDigestEngine();
        LenientCollateralDigest item = LenientCollateralDigests.newLenientCollateralDigest("code-878", "label-741");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

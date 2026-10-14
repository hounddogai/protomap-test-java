package com.acme.finance.credit.covenant.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CovenantDigestEngine engine = CovenantDigestEngines.defaultCovenantDigestEngine();
        CovenantDigest item = CovenantDigests.newCovenantDigest("code-115", "label-940");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

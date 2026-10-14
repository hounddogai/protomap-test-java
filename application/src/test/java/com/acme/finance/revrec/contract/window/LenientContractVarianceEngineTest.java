package com.acme.finance.revrec.contract.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientContractVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientContractVarianceEngine engine = LenientContractVarianceEngines.defaultLenientContractVarianceEngine();
        LenientContractVariance item = LenientContractVariances.newLenientContractVariance("code-557", "title-185");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

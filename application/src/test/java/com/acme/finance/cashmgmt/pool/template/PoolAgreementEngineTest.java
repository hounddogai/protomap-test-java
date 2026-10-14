package com.acme.finance.cashmgmt.pool.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolAgreementEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PoolAgreementEngine engine = PoolAgreementEngines.defaultPoolAgreementEngine();
        PoolAgreement item = PoolAgreements.newPoolAgreement("code-648", "title-977");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

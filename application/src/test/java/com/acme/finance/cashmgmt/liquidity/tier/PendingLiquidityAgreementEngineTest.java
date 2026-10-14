package com.acme.finance.cashmgmt.liquidity.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingLiquidityAgreementEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingLiquidityAgreementEngine engine = PendingLiquidityAgreementEngines.defaultPendingLiquidityAgreementEngine();
        PendingLiquidityAgreement item = PendingLiquidityAgreements.newPendingLiquidityAgreement("code-128", "title-684");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

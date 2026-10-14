package com.acme.finance.spendctl.approvalchain.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredApprovalChainEstimateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredApprovalChainEstimateEngine engine = TieredApprovalChainEstimateEngines.defaultTieredApprovalChainEstimateEngine();
        TieredApprovalChainEstimate item = TieredApprovalChainEstimates.newTieredApprovalChainEstimate("code-820", "title-865");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

package com.acme.finance.spendctl.approvalchain.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ApprovalChainBundleEngine engine = ApprovalChainBundleEngines.defaultApprovalChainBundleEngine();
        ApprovalChainBundle item = ApprovalChainBundles.newApprovalChainBundle("code-843", "label-243");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

package com.acme.finance.spendctl.approvalchain.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ApprovalChainDigestEngine engine = ApprovalChainDigestEngines.defaultApprovalChainDigestEngine();
        ApprovalChainDigest item = ApprovalChainDigests.newApprovalChainDigest("code-707", "label-445");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

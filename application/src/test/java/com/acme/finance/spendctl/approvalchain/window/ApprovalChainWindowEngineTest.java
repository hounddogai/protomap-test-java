package com.acme.finance.spendctl.approvalchain.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainWindowEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ApprovalChainWindowEngine engine = ApprovalChainWindowEngines.defaultApprovalChainWindowEngine();
        ApprovalChainWindow item = ApprovalChainWindows.newApprovalChainWindow("code-975", "label-43");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

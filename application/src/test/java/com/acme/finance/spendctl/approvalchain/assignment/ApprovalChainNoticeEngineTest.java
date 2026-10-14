package com.acme.finance.spendctl.approvalchain.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ApprovalChainNoticeEngine engine = ApprovalChainNoticeEngines.defaultApprovalChainNoticeEngine();
        ApprovalChainNotice item = ApprovalChainNotices.newApprovalChainNotice("code-121", "name-146");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

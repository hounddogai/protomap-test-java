package com.acme.finance.spendctl.approvalchain.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ApprovalChainSegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ApprovalChainSegmentEngine engine = ApprovalChainSegmentEngines.defaultApprovalChainSegmentEngine(Flags.newRegistry());
        ApprovalChainSegment item = ApprovalChainSegments.newApprovalChainSegment("code-181", "label-58");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

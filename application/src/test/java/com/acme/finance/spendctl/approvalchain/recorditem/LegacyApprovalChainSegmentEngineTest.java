package com.acme.finance.spendctl.approvalchain.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyApprovalChainSegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyApprovalChainSegmentEngine engine = LegacyApprovalChainSegmentEngines.defaultLegacyApprovalChainSegmentEngine();
        LegacyApprovalChainSegment item = LegacyApprovalChainSegments.newLegacyApprovalChainSegment("code-704", "label-272");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

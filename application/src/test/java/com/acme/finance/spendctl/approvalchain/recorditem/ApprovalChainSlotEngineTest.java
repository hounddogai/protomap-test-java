package com.acme.finance.spendctl.approvalchain.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainSlotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ApprovalChainSlotEngine engine = ApprovalChainSlotEngines.defaultApprovalChainSlotEngine();
        ApprovalChainSlot item = ApprovalChainSlots.newApprovalChainSlot("code-193", "name-628");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

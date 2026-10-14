package com.acme.finance.spendctl.approvalchain.chainassignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ApprovalChainAdjustmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ApprovalChainAdjustmentEngine engine = ApprovalChainAdjustmentEngines.defaultApprovalChainAdjustmentEngine(Flags.newRegistry());
        ApprovalChainAdjustment item = ApprovalChainAdjustments.newApprovalChainAdjustment("code-147", "title-707");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

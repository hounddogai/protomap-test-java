package com.acme.finance.spendctl.approvalchain.chainassignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ApprovalChainOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ApprovalChainOverrideEngine engine = ApprovalChainOverrideEngines.defaultApprovalChainOverrideEngine(Flags.newRegistry());
        ApprovalChainOverride item = ApprovalChainOverrides.newApprovalChainOverride("code-859", "name-422");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

package com.acme.finance.spendctl.approvalchain.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ManualApprovalChainClaimEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualApprovalChainClaimEngine engine = ManualApprovalChainClaimEngines.defaultManualApprovalChainClaimEngine(Flags.newRegistry());
        ManualApprovalChainClaim item = ManualApprovalChainClaims.newManualApprovalChainClaim("code-251", "name-505");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

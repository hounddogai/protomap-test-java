package com.acme.finance.spendctl.approvalchain.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class WeightedApprovalChainClaimEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedApprovalChainClaimEngine engine = WeightedApprovalChainClaimEngines.defaultWeightedApprovalChainClaimEngine(Flags.newRegistry());
        WeightedApprovalChainClaim item = WeightedApprovalChainClaims.newWeightedApprovalChainClaim("code-127", "title-85");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

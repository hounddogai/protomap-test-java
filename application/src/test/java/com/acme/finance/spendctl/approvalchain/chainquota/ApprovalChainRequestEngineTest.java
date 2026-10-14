package com.acme.finance.spendctl.approvalchain.chainquota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ApprovalChainRequestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ApprovalChainRequestEngine engine = ApprovalChainRequestEngines.defaultApprovalChainRequestEngine(Flags.newRegistry());
        ApprovalChainRequest item = ApprovalChainRequests.newApprovalChainRequest("code-979", "title-920");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

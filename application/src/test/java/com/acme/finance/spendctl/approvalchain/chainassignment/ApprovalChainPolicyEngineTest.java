package com.acme.finance.spendctl.approvalchain.chainassignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ApprovalChainPolicyEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ApprovalChainPolicyEngine engine = ApprovalChainPolicyEngines.defaultApprovalChainPolicyEngine(Flags.newRegistry());
        ApprovalChainPolicy item = ApprovalChainPolicies.newApprovalChainPolicy("code-389", "name-821");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

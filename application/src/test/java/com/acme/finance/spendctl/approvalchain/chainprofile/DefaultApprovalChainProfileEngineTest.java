package com.acme.finance.spendctl.approvalchain.chainprofile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DefaultApprovalChainProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultApprovalChainProfileEngine engine = DefaultApprovalChainProfileEngines.defaultDefaultApprovalChainProfileEngine(Flags.newRegistry());
        DefaultApprovalChainProfile item = DefaultApprovalChainProfiles.newDefaultApprovalChainProfile("code-79", "label-759");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

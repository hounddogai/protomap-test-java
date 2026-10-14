package com.acme.finance.spendctl.approvalchain.chainprofile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class GlobalApprovalChainProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalApprovalChainProfileEngine engine = GlobalApprovalChainProfileEngines.defaultGlobalApprovalChainProfileEngine(Flags.newRegistry());
        GlobalApprovalChainProfile item = GlobalApprovalChainProfiles.newGlobalApprovalChainProfile("code-647", "title-693");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

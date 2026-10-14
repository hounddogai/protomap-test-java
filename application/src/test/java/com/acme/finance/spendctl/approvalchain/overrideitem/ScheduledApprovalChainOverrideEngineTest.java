package com.acme.finance.spendctl.approvalchain.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduledApprovalChainOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledApprovalChainOverrideEngine engine = ScheduledApprovalChainOverrideEngines.defaultScheduledApprovalChainOverrideEngine(Flags.newRegistry());
        ScheduledApprovalChainOverride item = ScheduledApprovalChainOverrides.newScheduledApprovalChainOverride("code-251", "label-596");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

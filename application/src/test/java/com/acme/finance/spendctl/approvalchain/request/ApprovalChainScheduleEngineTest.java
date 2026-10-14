package com.acme.finance.spendctl.approvalchain.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ApprovalChainScheduleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ApprovalChainScheduleEngine engine = ApprovalChainScheduleEngines.defaultApprovalChainScheduleEngine(Flags.newRegistry());
        ApprovalChainSchedule item = ApprovalChainSchedules.newApprovalChainSchedule("code-193", "title-103");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

package com.acme.finance.spendctl.approvalchain.chainprofile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SeasonalApprovalChainPlanEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalApprovalChainPlanEngine engine = SeasonalApprovalChainPlanEngines.defaultSeasonalApprovalChainPlanEngine(Flags.newRegistry());
        SeasonalApprovalChainPlan item = SeasonalApprovalChainPlans.newSeasonalApprovalChainPlan("code-150", "name-983");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

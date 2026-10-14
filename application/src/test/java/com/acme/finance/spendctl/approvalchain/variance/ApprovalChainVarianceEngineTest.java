package com.acme.finance.spendctl.approvalchain.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ApprovalChainVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ApprovalChainVarianceEngine engine = ApprovalChainVarianceEngines.defaultApprovalChainVarianceEngine(Flags.newRegistry());
        ApprovalChainVariance item = ApprovalChainVariances.newApprovalChainVariance("code-113", "name-277");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

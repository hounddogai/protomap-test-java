package com.acme.finance.spendctl.approvalchain.chainoverride;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AdaptiveApprovalChainVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveApprovalChainVarianceEngine engine = AdaptiveApprovalChainVarianceEngines.defaultAdaptiveApprovalChainVarianceEngine(Flags.newRegistry());
        AdaptiveApprovalChainVariance item = AdaptiveApprovalChainVariances.newAdaptiveApprovalChainVariance("code-566", "label-241");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

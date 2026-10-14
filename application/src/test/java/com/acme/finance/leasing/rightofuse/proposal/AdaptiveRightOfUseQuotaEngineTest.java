package com.acme.finance.leasing.rightofuse.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveRightOfUseQuotaEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveRightOfUseQuotaEngine engine = AdaptiveRightOfUseQuotaEngines.defaultAdaptiveRightOfUseQuotaEngine();
        AdaptiveRightOfUseQuota item = AdaptiveRightOfUseQuotas.newAdaptiveRightOfUseQuota("code-906", "title-952");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

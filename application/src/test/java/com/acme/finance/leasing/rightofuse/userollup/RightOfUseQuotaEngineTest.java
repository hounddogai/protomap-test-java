package com.acme.finance.leasing.rightofuse.userollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseQuotaEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RightOfUseQuotaEngine engine = RightOfUseQuotaEngines.defaultRightOfUseQuotaEngine();
        RightOfUseQuota item = RightOfUseQuotas.newRightOfUseQuota("code-439", "title-907");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

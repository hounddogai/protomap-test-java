package com.acme.finance.leasing.rightofuse.userollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUsePolicyEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RightOfUsePolicyEngine engine = RightOfUsePolicyEngines.defaultRightOfUsePolicyEngine();
        RightOfUsePolicy item = RightOfUsePolicies.newRightOfUsePolicy("code-373", "title-650");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

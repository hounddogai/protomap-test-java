package com.acme.finance.leasing.rightofuse.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseRuleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RightOfUseRuleEngine engine = RightOfUseRuleEngines.defaultRightOfUseRuleEngine();
        RightOfUseRule item = RightOfUseRules.newRightOfUseRule("code-16", "label-50");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

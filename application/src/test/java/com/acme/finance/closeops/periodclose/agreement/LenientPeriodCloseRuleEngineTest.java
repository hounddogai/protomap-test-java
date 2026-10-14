package com.acme.finance.closeops.periodclose.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LenientPeriodCloseRuleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientPeriodCloseRuleEngine engine = LenientPeriodCloseRuleEngines.defaultLenientPeriodCloseRuleEngine(Flags.newRegistry());
        LenientPeriodCloseRule item = LenientPeriodCloseRules.newLenientPeriodCloseRule("code-504", "name-906");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

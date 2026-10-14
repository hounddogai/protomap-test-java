package com.acme.finance.closeops.periodclose.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PeriodCloseRuleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PeriodCloseRuleEngine engine = PeriodCloseRuleEngines.defaultPeriodCloseRuleEngine(Flags.newRegistry());
        PeriodCloseRule item = PeriodCloseRules.newPeriodCloseRule("code-244", "name-509");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

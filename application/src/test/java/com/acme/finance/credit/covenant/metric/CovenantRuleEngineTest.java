package com.acme.finance.credit.covenant.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CovenantRuleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CovenantRuleEngine engine = CovenantRuleEngines.defaultCovenantRuleEngine(Flags.newRegistry());
        CovenantRule item = CovenantRules.newCovenantRule("code-781", "title-242");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

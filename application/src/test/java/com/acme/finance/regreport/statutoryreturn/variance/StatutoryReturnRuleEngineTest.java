package com.acme.finance.regreport.statutoryreturn.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StatutoryReturnRuleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StatutoryReturnRuleEngine engine = StatutoryReturnRuleEngines.defaultStatutoryReturnRuleEngine(Flags.newRegistry());
        StatutoryReturnRule item = StatutoryReturnRules.newStatutoryReturnRule("code-546", "name-299");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

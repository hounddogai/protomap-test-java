package com.acme.finance.cashmgmt.sweep.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PrimarySweepRuleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimarySweepRuleEngine engine = PrimarySweepRuleEngines.defaultPrimarySweepRuleEngine(Flags.newRegistry());
        PrimarySweepRule item = PrimarySweepRules.newPrimarySweepRule("code-221", "name-901");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

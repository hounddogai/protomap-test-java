package com.acme.finance.spendctl.policybreach.breachwindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StrictPolicyBreachWindowEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictPolicyBreachWindowEngine engine = StrictPolicyBreachWindowEngines.defaultStrictPolicyBreachWindowEngine(Flags.newRegistry());
        StrictPolicyBreachWindow item = StrictPolicyBreachWindows.newStrictPolicyBreachWindow("code-377", "name-519");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

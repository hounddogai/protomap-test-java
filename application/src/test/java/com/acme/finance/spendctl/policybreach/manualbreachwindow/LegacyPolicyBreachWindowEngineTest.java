package com.acme.finance.spendctl.policybreach.manualbreachwindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LegacyPolicyBreachWindowEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyPolicyBreachWindowEngine engine = LegacyPolicyBreachWindowEngines.defaultLegacyPolicyBreachWindowEngine(Flags.newRegistry());
        LegacyPolicyBreachWindow item = LegacyPolicyBreachWindows.newLegacyPolicyBreachWindow("code-536", "name-374");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

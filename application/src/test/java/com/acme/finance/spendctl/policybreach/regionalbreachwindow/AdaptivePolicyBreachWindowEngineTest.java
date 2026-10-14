package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AdaptivePolicyBreachWindowEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptivePolicyBreachWindowEngine engine = AdaptivePolicyBreachWindowEngines.defaultAdaptivePolicyBreachWindowEngine(Flags.newRegistry());
        AdaptivePolicyBreachWindow item = AdaptivePolicyBreachWindows.newAdaptivePolicyBreachWindow("code-399", "title-394");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

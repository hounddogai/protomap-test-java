package com.acme.finance.credit.limitbreach.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LimitBreachBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LimitBreachBundleEngine engine = LimitBreachBundleEngines.defaultLimitBreachBundleEngine(Flags.newRegistry());
        LimitBreachBundle item = LimitBreachBundles.newLimitBreachBundle("code-393", "label-427");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

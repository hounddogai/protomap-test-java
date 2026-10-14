package com.acme.finance.investor.nav.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class NavOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        NavOverrideEngine engine = NavOverrideEngines.defaultNavOverrideEngine(Flags.newRegistry());
        NavOverride item = NavOverrides.newNavOverride("code-499", "label-755");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

package com.acme.finance.investor.nav.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class NavBaselineEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        NavBaselineEngine engine = NavBaselineEngines.defaultNavBaselineEngine(Flags.newRegistry());
        NavBaseline item = NavBaselines.newNavBaseline("code-277", "label-903");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

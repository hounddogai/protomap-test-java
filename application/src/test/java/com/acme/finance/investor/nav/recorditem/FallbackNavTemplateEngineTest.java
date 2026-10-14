package com.acme.finance.investor.nav.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FallbackNavTemplateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackNavTemplateEngine engine = FallbackNavTemplateEngines.defaultFallbackNavTemplateEngine(Flags.newRegistry());
        FallbackNavTemplate item = FallbackNavTemplates.newFallbackNavTemplate("code-85", "title-362");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

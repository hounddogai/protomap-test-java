package com.acme.finance.revrec.performanceobligation.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PerformanceObligationTemplateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PerformanceObligationTemplateEngine engine = PerformanceObligationTemplateEngines.defaultPerformanceObligationTemplateEngine(Flags.newRegistry());
        PerformanceObligationTemplate item = PerformanceObligationTemplates.newPerformanceObligationTemplate("code-311", "label-660");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

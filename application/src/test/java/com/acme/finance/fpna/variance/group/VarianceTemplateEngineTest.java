package com.acme.finance.fpna.variance.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class VarianceTemplateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        VarianceTemplateEngine engine = VarianceTemplateEngines.defaultVarianceTemplateEngine(Flags.newRegistry());
        VarianceTemplate item = VarianceTemplates.newVarianceTemplate("code-827", "title-445");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

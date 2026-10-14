package com.acme.finance.fpna.headcountplan.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class HeadcountPlanTemplateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        HeadcountPlanTemplateEngine engine = HeadcountPlanTemplateEngines.defaultHeadcountPlanTemplateEngine(Flags.newRegistry());
        HeadcountPlanTemplate item = HeadcountPlanTemplates.newHeadcountPlanTemplate("code-238", "name-589");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

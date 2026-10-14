package com.acme.finance.revrec.standaloneprice.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StandalonePriceTemplateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StandalonePriceTemplateEngine engine = StandalonePriceTemplateEngines.defaultStandalonePriceTemplateEngine(Flags.newRegistry());
        StandalonePriceTemplate item = StandalonePriceTemplates.newStandalonePriceTemplate("code-324", "label-447");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

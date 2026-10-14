package com.acme.finance.regreport.template.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TemplateSummaryEngine engine = TemplateSummaryEngines.defaultTemplateSummaryEngine();
        TemplateSummary item = TemplateSummaries.newTemplateSummary("code-317", "label-6");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

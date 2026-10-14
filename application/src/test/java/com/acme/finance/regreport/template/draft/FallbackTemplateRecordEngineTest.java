package com.acme.finance.regreport.template.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FallbackTemplateRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackTemplateRecordEngine engine = FallbackTemplateRecordEngines.defaultFallbackTemplateRecordEngine(Flags.newRegistry());
        FallbackTemplateRecord item = FallbackTemplateRecords.newFallbackTemplateRecord("code-645", "name-668");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

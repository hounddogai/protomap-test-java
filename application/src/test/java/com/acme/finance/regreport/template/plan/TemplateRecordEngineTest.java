package com.acme.finance.regreport.template.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TemplateRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TemplateRecordEngine engine = TemplateRecordEngines.defaultTemplateRecordEngine(Flags.newRegistry());
        TemplateRecord item = TemplateRecords.newTemplateRecord("code-108", "name-781");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

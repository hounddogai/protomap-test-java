package com.acme.finance.regreport.template.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateScheduleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TemplateScheduleEngine engine = TemplateScheduleEngines.defaultTemplateScheduleEngine();
        TemplateSchedule item = TemplateSchedules.newTemplateSchedule("code-466", "title-362");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

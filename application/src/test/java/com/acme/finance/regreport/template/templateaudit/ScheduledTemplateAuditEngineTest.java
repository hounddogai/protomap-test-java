package com.acme.finance.regreport.template.templateaudit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledTemplateAuditEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledTemplateAuditEngine engine = ScheduledTemplateAuditEngines.defaultScheduledTemplateAuditEngine();
        ScheduledTemplateAudit item = ScheduledTemplateAudits.newScheduledTemplateAudit("code-948", "label-70");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

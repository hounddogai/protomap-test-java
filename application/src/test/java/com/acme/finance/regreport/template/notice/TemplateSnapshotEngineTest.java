package com.acme.finance.regreport.template.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TemplateSnapshotEngine engine = TemplateSnapshotEngines.defaultTemplateSnapshotEngine();
        TemplateSnapshot item = TemplateSnapshots.newTemplateSnapshot("code-207", "title-932");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

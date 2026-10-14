package com.acme.finance.regreport.template.templatemanifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BatchedTemplateSegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedTemplateSegmentEngine engine = BatchedTemplateSegmentEngines.defaultBatchedTemplateSegmentEngine(Flags.newRegistry());
        BatchedTemplateSegment item = BatchedTemplateSegments.newBatchedTemplateSegment("code-557", "name-512");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

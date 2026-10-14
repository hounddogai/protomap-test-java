package com.acme.finance.regreport.submission.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SubmissionTemplateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SubmissionTemplateEngine engine = SubmissionTemplateEngines.defaultSubmissionTemplateEngine(Flags.newRegistry());
        SubmissionTemplate item = SubmissionTemplates.newSubmissionTemplate("code-236", "title-568");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

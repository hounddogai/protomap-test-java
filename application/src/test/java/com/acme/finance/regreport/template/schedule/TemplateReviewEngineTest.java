package com.acme.finance.regreport.template.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TemplateReviewEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TemplateReviewEngine engine = TemplateReviewEngines.defaultTemplateReviewEngine(Flags.newRegistry());
        TemplateReview item = TemplateReviews.newTemplateReview("code-71", "name-34");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

package com.acme.finance.regreport.submission.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AdaptiveSubmissionWindowEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveSubmissionWindowEngine engine = AdaptiveSubmissionWindowEngines.defaultAdaptiveSubmissionWindowEngine(Flags.newRegistry());
        AdaptiveSubmissionWindow item = AdaptiveSubmissionWindows.newAdaptiveSubmissionWindow("code-931", "name-177");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

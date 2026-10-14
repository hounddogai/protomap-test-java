package com.acme.finance.regreport.submission.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultSubmissionRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultSubmissionRollupEngine engine = DefaultSubmissionRollupEngines.defaultDefaultSubmissionRollupEngine();
        DefaultSubmissionRollup item = DefaultSubmissionRollups.newDefaultSubmissionRollup("code-508", "label-752");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

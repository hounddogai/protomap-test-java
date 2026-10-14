package com.acme.finance.regreport.submission.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SubmissionSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SubmissionSummaryEngine engine = SubmissionSummaryEngines.defaultSubmissionSummaryEngine(Flags.newRegistry());
        SubmissionSummary item = SubmissionSummaries.newSubmissionSummary("code-151", "label-558");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

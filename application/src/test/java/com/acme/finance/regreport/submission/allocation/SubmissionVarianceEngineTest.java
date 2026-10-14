package com.acme.finance.regreport.submission.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SubmissionVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SubmissionVarianceEngine engine = SubmissionVarianceEngines.defaultSubmissionVarianceEngine(Flags.newRegistry());
        SubmissionVariance item = SubmissionVariances.newSubmissionVariance("code-737", "label-897");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

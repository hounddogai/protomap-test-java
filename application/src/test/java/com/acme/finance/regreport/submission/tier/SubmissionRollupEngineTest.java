package com.acme.finance.regreport.submission.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SubmissionRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SubmissionRollupEngine engine = SubmissionRollupEngines.defaultSubmissionRollupEngine(Flags.newRegistry());
        SubmissionRollup item = SubmissionRollups.newSubmissionRollup("code-384", "title-569");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

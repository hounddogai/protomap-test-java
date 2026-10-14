package com.acme.finance.regreport.submission.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SubmissionExceptionEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SubmissionExceptionEngine engine = SubmissionExceptionEngines.defaultSubmissionExceptionEngine(Flags.newRegistry());
        SubmissionException item = SubmissionExceptions.newSubmissionException("code-577", "title-6");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

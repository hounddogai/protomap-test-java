package com.acme.finance.regreport.submission.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StrictSubmissionExceptionEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictSubmissionExceptionEngine engine = StrictSubmissionExceptionEngines.defaultStrictSubmissionExceptionEngine(Flags.newRegistry());
        StrictSubmissionException item = StrictSubmissionExceptions.newStrictSubmissionException("code-544", "label-44");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

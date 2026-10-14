package com.acme.finance.regreport.submission.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FallbackSubmissionOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackSubmissionOverrideEngine engine = FallbackSubmissionOverrideEngines.defaultFallbackSubmissionOverrideEngine(Flags.newRegistry());
        FallbackSubmissionOverride item = FallbackSubmissionOverrides.newFallbackSubmissionOverride("code-282", "name-731");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

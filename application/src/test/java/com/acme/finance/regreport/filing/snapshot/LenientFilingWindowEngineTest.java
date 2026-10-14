package com.acme.finance.regreport.filing.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LenientFilingWindowEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientFilingWindowEngine engine = LenientFilingWindowEngines.defaultLenientFilingWindowEngine(Flags.newRegistry());
        LenientFilingWindow item = LenientFilingWindows.newLenientFilingWindow("code-142", "title-217");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

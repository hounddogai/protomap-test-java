package com.acme.finance.investor.capitalcall.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FallbackCapitalCallScoreEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackCapitalCallScoreEngine engine = FallbackCapitalCallScoreEngines.defaultFallbackCapitalCallScoreEngine(Flags.newRegistry());
        FallbackCapitalCallScore item = FallbackCapitalCallScores.newFallbackCapitalCallScore("code-834", "label-94");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

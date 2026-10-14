package com.acme.finance.taxops.withholding.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingScoreEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WithholdingScoreEngine engine = WithholdingScoreEngines.defaultWithholdingScoreEngine();
        WithholdingScore item = WithholdingScores.newWithholdingScore("code-925", "label-14");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

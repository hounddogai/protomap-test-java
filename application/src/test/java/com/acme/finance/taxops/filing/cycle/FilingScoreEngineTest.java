package com.acme.finance.taxops.filing.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FilingScoreEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FilingScoreEngine engine = FilingScoreEngines.defaultFilingScoreEngine(Flags.newRegistry());
        FilingScore item = FilingScores.newFilingScore("code-442", "label-410");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

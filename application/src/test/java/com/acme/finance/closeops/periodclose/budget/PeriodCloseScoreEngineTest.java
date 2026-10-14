package com.acme.finance.closeops.periodclose.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PeriodCloseScoreEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PeriodCloseScoreEngine engine = PeriodCloseScoreEngines.defaultPeriodCloseScoreEngine(Flags.newRegistry());
        PeriodCloseScore item = PeriodCloseScores.newPeriodCloseScore("code-53", "name-339");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

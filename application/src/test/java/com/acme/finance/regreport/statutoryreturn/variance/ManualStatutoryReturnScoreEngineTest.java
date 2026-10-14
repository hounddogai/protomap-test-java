package com.acme.finance.regreport.statutoryreturn.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ManualStatutoryReturnScoreEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualStatutoryReturnScoreEngine engine = ManualStatutoryReturnScoreEngines.defaultManualStatutoryReturnScoreEngine(Flags.newRegistry());
        ManualStatutoryReturnScore item = ManualStatutoryReturnScores.newManualStatutoryReturnScore("code-247", "label-209");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

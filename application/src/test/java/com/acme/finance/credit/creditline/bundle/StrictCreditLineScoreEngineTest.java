package com.acme.finance.credit.creditline.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StrictCreditLineScoreEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictCreditLineScoreEngine engine = StrictCreditLineScoreEngines.defaultStrictCreditLineScoreEngine(Flags.newRegistry());
        StrictCreditLineScore item = StrictCreditLineScores.newStrictCreditLineScore("code-131", "label-142");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

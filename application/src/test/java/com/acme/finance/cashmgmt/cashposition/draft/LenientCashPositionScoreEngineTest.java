package com.acme.finance.cashmgmt.cashposition.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LenientCashPositionScoreEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientCashPositionScoreEngine engine = LenientCashPositionScoreEngines.defaultLenientCashPositionScoreEngine(Flags.newRegistry());
        LenientCashPositionScore item = LenientCashPositionScores.newLenientCashPositionScore("code-204", "title-465");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

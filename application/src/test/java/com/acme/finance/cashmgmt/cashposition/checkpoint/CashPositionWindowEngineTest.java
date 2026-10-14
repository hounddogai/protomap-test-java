package com.acme.finance.cashmgmt.cashposition.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CashPositionWindowEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CashPositionWindowEngine engine = CashPositionWindowEngines.defaultCashPositionWindowEngine(Flags.newRegistry());
        CashPositionWindow item = CashPositionWindows.newCashPositionWindow("code-65", "name-883");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

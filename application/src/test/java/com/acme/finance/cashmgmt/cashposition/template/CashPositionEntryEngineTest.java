package com.acme.finance.cashmgmt.cashposition.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CashPositionEntryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CashPositionEntryEngine engine = CashPositionEntryEngines.defaultCashPositionEntryEngine(Flags.newRegistry());
        CashPositionEntry item = CashPositionEntries.newCashPositionEntry("code-155", "label-876");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

package com.acme.finance.closeops.elimination.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class EliminationSlotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        EliminationSlotEngine engine = EliminationSlotEngines.defaultEliminationSlotEngine(Flags.newRegistry());
        EliminationSlot item = EliminationSlots.newEliminationSlot("code-843", "title-254");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

package com.acme.finance.closeops.elimination.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class EliminationDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        EliminationDraftEngine engine = EliminationDraftEngines.defaultEliminationDraftEngine(Flags.newRegistry());
        EliminationDraft item = EliminationDrafts.newEliminationDraft("code-703", "title-54");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

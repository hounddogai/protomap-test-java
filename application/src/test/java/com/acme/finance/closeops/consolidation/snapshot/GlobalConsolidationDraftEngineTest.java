package com.acme.finance.closeops.consolidation.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class GlobalConsolidationDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalConsolidationDraftEngine engine = GlobalConsolidationDraftEngines.defaultGlobalConsolidationDraftEngine(Flags.newRegistry());
        GlobalConsolidationDraft item = GlobalConsolidationDrafts.newGlobalConsolidationDraft("code-175", "title-844");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

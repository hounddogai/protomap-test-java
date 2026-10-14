package com.acme.finance.closeops.consolidation.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ConsolidationEntryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ConsolidationEntryEngine engine = ConsolidationEntryEngines.defaultConsolidationEntryEngine(Flags.newRegistry());
        ConsolidationEntry item = ConsolidationEntries.newConsolidationEntry("code-322", "title-821");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

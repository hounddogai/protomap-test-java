package com.acme.finance.closeops.journal.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DefaultJournalBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultJournalBundleEngine engine = DefaultJournalBundleEngines.defaultDefaultJournalBundleEngine(Flags.newRegistry());
        DefaultJournalBundle item = DefaultJournalBundles.newDefaultJournalBundle("code-206", "title-48");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

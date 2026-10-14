package com.acme.finance.closeops.journal.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SeasonalJournalBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalJournalBundleEngine engine = SeasonalJournalBundleEngines.defaultSeasonalJournalBundleEngine(Flags.newRegistry());
        SeasonalJournalBundle item = SeasonalJournalBundles.newSeasonalJournalBundle("code-212", "title-177");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

package com.acme.finance.closeops.journal.journalpolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class JournalManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        JournalManifestEngine engine = JournalManifestEngines.defaultJournalManifestEngine(Flags.newRegistry());
        JournalManifest item = JournalManifests.newJournalManifest("code-531", "name-350");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

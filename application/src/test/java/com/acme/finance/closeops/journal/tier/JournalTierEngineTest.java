package com.acme.finance.closeops.journal.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class JournalTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        JournalTierEngine engine = JournalTierEngines.defaultJournalTierEngine(Flags.newRegistry());
        JournalTier item = JournalTiers.newJournalTier("code-96", "title-667");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

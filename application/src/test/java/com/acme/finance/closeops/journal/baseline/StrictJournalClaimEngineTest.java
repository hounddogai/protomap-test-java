package com.acme.finance.closeops.journal.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StrictJournalClaimEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictJournalClaimEngine engine = StrictJournalClaimEngines.defaultStrictJournalClaimEngine(Flags.newRegistry());
        StrictJournalClaim item = StrictJournalClaims.newStrictJournalClaim("code-230", "name-206");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

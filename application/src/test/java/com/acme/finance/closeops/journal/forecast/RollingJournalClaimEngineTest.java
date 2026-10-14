package com.acme.finance.closeops.journal.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RollingJournalClaimEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingJournalClaimEngine engine = RollingJournalClaimEngines.defaultRollingJournalClaimEngine(Flags.newRegistry());
        RollingJournalClaim item = RollingJournalClaims.newRollingJournalClaim("code-303", "title-151");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

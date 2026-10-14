package com.acme.finance.closeops.journal.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RollingJournalAgreementEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingJournalAgreementEngine engine = RollingJournalAgreementEngines.defaultRollingJournalAgreementEngine(Flags.newRegistry());
        RollingJournalAgreement item = RollingJournalAgreements.newRollingJournalAgreement("code-800", "label-306");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

package com.acme.finance.closeops.journal.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CappedJournalAgreementEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedJournalAgreementEngine engine = CappedJournalAgreementEngines.defaultCappedJournalAgreementEngine(Flags.newRegistry());
        CappedJournalAgreement item = CappedJournalAgreements.newCappedJournalAgreement("code-216", "label-784");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

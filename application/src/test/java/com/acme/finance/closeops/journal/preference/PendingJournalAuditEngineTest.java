package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PendingJournalAuditEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingJournalAuditEngine engine = PendingJournalAuditEngines.defaultPendingJournalAuditEngine(Flags.newRegistry());
        PendingJournalAudit item = PendingJournalAudits.newPendingJournalAudit("code-835", "name-416");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}

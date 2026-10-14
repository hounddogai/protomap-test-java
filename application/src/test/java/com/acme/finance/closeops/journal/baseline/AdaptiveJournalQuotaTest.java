package com.acme.finance.closeops.journal.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveJournalQuotaTest {
    @Test
    void startsInDraft() {
        AdaptiveJournalQuota item = AdaptiveJournalQuotas.newAdaptiveJournalQuota("code-681", "label-341");
        assertEquals(AdaptiveJournalQuotaStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        AdaptiveJournalQuota item = AdaptiveJournalQuotas.newAdaptiveJournalQuota("code-681", "label-341");
        try {
            item.moveTo(AdaptiveJournalQuotaStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveJournalQuotaStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        AdaptiveJournalQuota item = AdaptiveJournalQuotas.newAdaptiveJournalQuota("code-681", "label-341");
        item.setStatus(AdaptiveJournalQuotaStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveJournalQuotaStatus.DRAFT), "move");
    }
}

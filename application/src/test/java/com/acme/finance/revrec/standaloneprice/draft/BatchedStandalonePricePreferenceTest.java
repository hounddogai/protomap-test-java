package com.acme.finance.revrec.standaloneprice.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedStandalonePricePreferenceTest {
    @Test
    void startsInDraft() {
        BatchedStandalonePricePreference item = BatchedStandalonePricePreferences.newBatchedStandalonePricePreference("code-295", "label-995");
        assertEquals(BatchedStandalonePricePreferenceStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        BatchedStandalonePricePreference item = BatchedStandalonePricePreferences.newBatchedStandalonePricePreference("code-295", "label-995");
        try {
            item.moveTo(BatchedStandalonePricePreferenceStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedStandalonePricePreferenceStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        BatchedStandalonePricePreference item = BatchedStandalonePricePreferences.newBatchedStandalonePricePreference("code-295", "label-995");
        item.setStatus(BatchedStandalonePricePreferenceStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedStandalonePricePreferenceStatus.DRAFT), "move");
    }
}

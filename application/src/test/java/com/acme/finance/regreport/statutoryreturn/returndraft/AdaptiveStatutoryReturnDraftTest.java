package com.acme.finance.regreport.statutoryreturn.returndraft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveStatutoryReturnDraftTest {
    @Test
    void startsInCreated() {
        AdaptiveStatutoryReturnDraft item = AdaptiveStatutoryReturnDrafts.newAdaptiveStatutoryReturnDraft("code-250", "label-382");
        assertEquals(AdaptiveStatutoryReturnDraftStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        AdaptiveStatutoryReturnDraft item = AdaptiveStatutoryReturnDrafts.newAdaptiveStatutoryReturnDraft("code-250", "label-382");
        try {
            item.moveTo(AdaptiveStatutoryReturnDraftStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveStatutoryReturnDraftStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        AdaptiveStatutoryReturnDraft item = AdaptiveStatutoryReturnDrafts.newAdaptiveStatutoryReturnDraft("code-250", "label-382");
        item.setStatus(AdaptiveStatutoryReturnDraftStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveStatutoryReturnDraftStatus.CREATED), "move");
    }
}

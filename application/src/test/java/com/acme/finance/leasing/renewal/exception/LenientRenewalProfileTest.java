package com.acme.finance.leasing.renewal.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientRenewalProfileTest {
    @Test
    void startsInDraft() {
        LenientRenewalProfile item = LenientRenewalProfiles.newLenientRenewalProfile("code-948", "label-41");
        assertEquals(LenientRenewalProfileStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        LenientRenewalProfile item = LenientRenewalProfiles.newLenientRenewalProfile("code-948", "label-41");
        try {
            item.moveTo(LenientRenewalProfileStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientRenewalProfileStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        LenientRenewalProfile item = LenientRenewalProfiles.newLenientRenewalProfile("code-948", "label-41");
        item.setStatus(LenientRenewalProfileStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientRenewalProfileStatus.DRAFT), "move");
    }
}

package com.acme.finance.credit.creditline.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineBundleTest {
    @Test
    void startsInNew() {
        CreditLineBundle item = CreditLineBundles.newCreditLineBundle("code-378", "title-395");
        assertEquals(CreditLineBundleStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        CreditLineBundle item = CreditLineBundles.newCreditLineBundle("code-378", "title-395");
        try {
            item.moveTo(CreditLineBundleStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CreditLineBundleStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        CreditLineBundle item = CreditLineBundles.newCreditLineBundle("code-378", "title-395");
        item.setStatus(CreditLineBundleStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CreditLineBundleStatus.NEW), "move");
    }
}

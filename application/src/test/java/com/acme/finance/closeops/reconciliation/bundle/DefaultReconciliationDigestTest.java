package com.acme.finance.closeops.reconciliation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultReconciliationDigestTest {
    @Test
    void startsInOpen() {
        DefaultReconciliationDigest item = DefaultReconciliationDigests.newDefaultReconciliationDigest("code-679", "title-200");
        assertEquals(DefaultReconciliationDigestStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        DefaultReconciliationDigest item = DefaultReconciliationDigests.newDefaultReconciliationDigest("code-679", "title-200");
        try {
            item.moveTo(DefaultReconciliationDigestStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultReconciliationDigestStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        DefaultReconciliationDigest item = DefaultReconciliationDigests.newDefaultReconciliationDigest("code-679", "title-200");
        item.setStatus(DefaultReconciliationDigestStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultReconciliationDigestStatus.OPEN), "move");
    }
}

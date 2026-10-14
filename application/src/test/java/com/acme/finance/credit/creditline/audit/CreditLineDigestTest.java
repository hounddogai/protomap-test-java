package com.acme.finance.credit.creditline.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineDigestTest {
    @Test
    void startsInNew() {
        CreditLineDigest item = CreditLineDigests.newCreditLineDigest("code-458", "name-433");
        assertEquals(CreditLineDigestStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        CreditLineDigest item = CreditLineDigests.newCreditLineDigest("code-458", "name-433");
        try {
            item.moveTo(CreditLineDigestStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CreditLineDigestStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        CreditLineDigest item = CreditLineDigests.newCreditLineDigest("code-458", "name-433");
        item.setStatus(CreditLineDigestStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CreditLineDigestStatus.NEW), "move");
    }
}

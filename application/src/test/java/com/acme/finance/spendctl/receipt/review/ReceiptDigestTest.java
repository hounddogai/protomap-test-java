package com.acme.finance.spendctl.receipt.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptDigestTest {
    @Test
    void startsInRequested() {
        ReceiptDigest item = ReceiptDigests.newReceiptDigest("code-738", "label-578");
        assertEquals(ReceiptDigestStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        ReceiptDigest item = ReceiptDigests.newReceiptDigest("code-738", "label-578");
        try {
            item.moveTo(ReceiptDigestStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReceiptDigestStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ReceiptDigest item = ReceiptDigests.newReceiptDigest("code-738", "label-578");
        item.setStatus(ReceiptDigestStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReceiptDigestStatus.REQUESTED), "move");
    }
}

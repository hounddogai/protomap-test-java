package com.acme.finance.spendctl.receipt.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptCheckpointTest {
    @Test
    void startsInRequested() {
        ReceiptCheckpoint item = ReceiptCheckpoints.newReceiptCheckpoint("code-124", "title-859");
        assertEquals(ReceiptCheckpointStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        ReceiptCheckpoint item = ReceiptCheckpoints.newReceiptCheckpoint("code-124", "title-859");
        try {
            item.moveTo(ReceiptCheckpointStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReceiptCheckpointStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ReceiptCheckpoint item = ReceiptCheckpoints.newReceiptCheckpoint("code-124", "title-859");
        item.setStatus(ReceiptCheckpointStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReceiptCheckpointStatus.REQUESTED), "move");
    }
}

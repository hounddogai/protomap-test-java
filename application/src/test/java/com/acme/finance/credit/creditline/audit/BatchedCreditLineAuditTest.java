package com.acme.finance.credit.creditline.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedCreditLineAuditTest {
    @Test
    void startsInDraft() {
        BatchedCreditLineAudit item = BatchedCreditLineAudits.newBatchedCreditLineAudit("code-292", "label-90");
        assertEquals(BatchedCreditLineAuditStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        BatchedCreditLineAudit item = BatchedCreditLineAudits.newBatchedCreditLineAudit("code-292", "label-90");
        try {
            item.moveTo(BatchedCreditLineAuditStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedCreditLineAuditStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        BatchedCreditLineAudit item = BatchedCreditLineAudits.newBatchedCreditLineAudit("code-292", "label-90");
        item.setStatus(BatchedCreditLineAuditStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedCreditLineAuditStatus.DRAFT), "move");
    }
}

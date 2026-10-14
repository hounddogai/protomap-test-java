package com.acme.finance.credit.creditline.lineplan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineAuditTest {
    @Test
    void startsInOpen() {
        CreditLineAudit item = CreditLineAudits.newCreditLineAudit("code-246", "label-947");
        assertEquals(CreditLineAuditStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        CreditLineAudit item = CreditLineAudits.newCreditLineAudit("code-246", "label-947");
        try {
            item.moveTo(CreditLineAuditStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CreditLineAuditStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CreditLineAudit item = CreditLineAudits.newCreditLineAudit("code-246", "label-947");
        item.setStatus(CreditLineAuditStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CreditLineAuditStatus.OPEN), "move");
    }
}

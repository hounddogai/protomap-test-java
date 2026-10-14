package com.acme.finance.revrec.billing.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingLedgerTest {
    @Test
    void startsInOpen() {
        BillingLedger item = BillingLedgers.newBillingLedger("code-732", "label-899");
        assertEquals(BillingLedgerStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        BillingLedger item = BillingLedgers.newBillingLedger("code-732", "label-899");
        try {
            item.moveTo(BillingLedgerStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BillingLedgerStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        BillingLedger item = BillingLedgers.newBillingLedger("code-732", "label-899");
        item.setStatus(BillingLedgerStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BillingLedgerStatus.OPEN), "move");
    }
}

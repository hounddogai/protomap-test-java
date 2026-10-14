package com.acme.finance.spendctl.receipt.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedReceiptClaimTest {
    @Test
    void startsInPlanned() {
        WeightedReceiptClaim item = WeightedReceiptClaims.newWeightedReceiptClaim("code-912", "name-480");
        assertEquals(WeightedReceiptClaimStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        WeightedReceiptClaim item = WeightedReceiptClaims.newWeightedReceiptClaim("code-912", "name-480");
        try {
            item.moveTo(WeightedReceiptClaimStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedReceiptClaimStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        WeightedReceiptClaim item = WeightedReceiptClaims.newWeightedReceiptClaim("code-912", "name-480");
        item.setStatus(WeightedReceiptClaimStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedReceiptClaimStatus.PLANNED), "move");
    }
}

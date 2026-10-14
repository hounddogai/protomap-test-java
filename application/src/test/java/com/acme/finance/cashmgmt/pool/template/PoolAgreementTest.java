package com.acme.finance.cashmgmt.pool.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolAgreementTest {
    @Test
    void startsInPlanned() {
        PoolAgreement item = PoolAgreements.newPoolAgreement("code-648", "title-977");
        assertEquals(PoolAgreementStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        PoolAgreement item = PoolAgreements.newPoolAgreement("code-648", "title-977");
        try {
            item.moveTo(PoolAgreementStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PoolAgreementStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        PoolAgreement item = PoolAgreements.newPoolAgreement("code-648", "title-977");
        item.setStatus(PoolAgreementStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PoolAgreementStatus.PLANNED), "move");
    }
}

package com.acme.finance.cashmgmt.pool.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredPoolAgreementTest {
    @Test
    void startsInRequested() {
        TieredPoolAgreement item = TieredPoolAgreements.newTieredPoolAgreement("code-223", "name-389");
        assertEquals(TieredPoolAgreementStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        TieredPoolAgreement item = TieredPoolAgreements.newTieredPoolAgreement("code-223", "name-389");
        try {
            item.moveTo(TieredPoolAgreementStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredPoolAgreementStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        TieredPoolAgreement item = TieredPoolAgreements.newTieredPoolAgreement("code-223", "name-389");
        item.setStatus(TieredPoolAgreementStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredPoolAgreementStatus.REQUESTED), "move");
    }
}

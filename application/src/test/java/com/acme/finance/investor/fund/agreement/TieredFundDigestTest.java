package com.acme.finance.investor.fund.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredFundDigestTest {
    @Test
    void startsInProposed() {
        TieredFundDigest item = TieredFundDigests.newTieredFundDigest("code-535", "name-610");
        assertEquals(TieredFundDigestStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        TieredFundDigest item = TieredFundDigests.newTieredFundDigest("code-535", "name-610");
        try {
            item.moveTo(TieredFundDigestStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredFundDigestStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        TieredFundDigest item = TieredFundDigests.newTieredFundDigest("code-535", "name-610");
        item.setStatus(TieredFundDigestStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredFundDigestStatus.PROPOSED), "move");
    }
}

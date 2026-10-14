package com.acme.finance.taxops.taxreturn.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryTaxReturnDigestTest {
    @Test
    void startsInProposed() {
        PrimaryTaxReturnDigest item = PrimaryTaxReturnDigests.newPrimaryTaxReturnDigest("code-269", "title-42");
        assertEquals(PrimaryTaxReturnDigestStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        PrimaryTaxReturnDigest item = PrimaryTaxReturnDigests.newPrimaryTaxReturnDigest("code-269", "title-42");
        try {
            item.moveTo(PrimaryTaxReturnDigestStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryTaxReturnDigestStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PrimaryTaxReturnDigest item = PrimaryTaxReturnDigests.newPrimaryTaxReturnDigest("code-269", "title-42");
        item.setStatus(PrimaryTaxReturnDigestStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryTaxReturnDigestStatus.PROPOSED), "move");
    }
}

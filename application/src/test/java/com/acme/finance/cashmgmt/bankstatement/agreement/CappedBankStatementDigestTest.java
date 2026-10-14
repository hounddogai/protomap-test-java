package com.acme.finance.cashmgmt.bankstatement.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedBankStatementDigestTest {
    @Test
    void startsInProposed() {
        CappedBankStatementDigest item = CappedBankStatementDigests.newCappedBankStatementDigest("code-38", "name-90");
        assertEquals(CappedBankStatementDigestStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        CappedBankStatementDigest item = CappedBankStatementDigests.newCappedBankStatementDigest("code-38", "name-90");
        try {
            item.moveTo(CappedBankStatementDigestStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedBankStatementDigestStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        CappedBankStatementDigest item = CappedBankStatementDigests.newCappedBankStatementDigest("code-38", "name-90");
        item.setStatus(CappedBankStatementDigestStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedBankStatementDigestStatus.PROPOSED), "move");
    }
}

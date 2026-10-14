package com.acme.finance.cashmgmt.bankstatement.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackBankStatementRequestTest {
    @Test
    void startsInProposed() {
        FallbackBankStatementRequest item = FallbackBankStatementRequests.newFallbackBankStatementRequest("code-129", "name-812");
        assertEquals(FallbackBankStatementRequestStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        FallbackBankStatementRequest item = FallbackBankStatementRequests.newFallbackBankStatementRequest("code-129", "name-812");
        try {
            item.moveTo(FallbackBankStatementRequestStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackBankStatementRequestStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        FallbackBankStatementRequest item = FallbackBankStatementRequests.newFallbackBankStatementRequest("code-129", "name-812");
        item.setStatus(FallbackBankStatementRequestStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackBankStatementRequestStatus.PROPOSED), "move");
    }
}

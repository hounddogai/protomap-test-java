package com.acme.finance.revrec.contract.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultContractRequestTest {
    @Test
    void startsInOpen() {
        DefaultContractRequest item = DefaultContractRequests.newDefaultContractRequest("code-659", "label-680");
        assertEquals(DefaultContractRequestStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        DefaultContractRequest item = DefaultContractRequests.newDefaultContractRequest("code-659", "label-680");
        try {
            item.moveTo(DefaultContractRequestStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultContractRequestStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        DefaultContractRequest item = DefaultContractRequests.newDefaultContractRequest("code-659", "label-680");
        item.setStatus(DefaultContractRequestStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultContractRequestStatus.OPEN), "move");
    }
}

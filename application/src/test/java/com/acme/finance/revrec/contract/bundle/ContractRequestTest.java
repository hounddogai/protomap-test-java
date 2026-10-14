package com.acme.finance.revrec.contract.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractRequestTest {
    @Test
    void startsInDraft() {
        ContractRequest item = ContractRequests.newContractRequest("code-579", "label-730");
        assertEquals(ContractRequestStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        ContractRequest item = ContractRequests.newContractRequest("code-579", "label-730");
        try {
            item.moveTo(ContractRequestStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ContractRequestStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ContractRequest item = ContractRequests.newContractRequest("code-579", "label-730");
        item.setStatus(ContractRequestStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ContractRequestStatus.DRAFT), "move");
    }
}

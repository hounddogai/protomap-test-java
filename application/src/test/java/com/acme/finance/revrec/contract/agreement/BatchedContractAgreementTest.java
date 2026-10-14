package com.acme.finance.revrec.contract.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedContractAgreementTest {
    @Test
    void startsInProposed() {
        BatchedContractAgreement item = BatchedContractAgreements.newBatchedContractAgreement("code-166", "name-531");
        assertEquals(BatchedContractAgreementStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        BatchedContractAgreement item = BatchedContractAgreements.newBatchedContractAgreement("code-166", "name-531");
        try {
            item.moveTo(BatchedContractAgreementStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedContractAgreementStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        BatchedContractAgreement item = BatchedContractAgreements.newBatchedContractAgreement("code-166", "name-531");
        item.setStatus(BatchedContractAgreementStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedContractAgreementStatus.PROPOSED), "move");
    }
}

package com.acme.finance.revrec.contract.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractClaimTest {
    @Test
    void startsInIdle() {
        ContractClaim item = ContractClaims.newContractClaim("code-244", "title-974");
        assertEquals(ContractClaimStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        ContractClaim item = ContractClaims.newContractClaim("code-244", "title-974");
        try {
            item.moveTo(ContractClaimStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ContractClaimStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ContractClaim item = ContractClaims.newContractClaim("code-244", "title-974");
        item.setStatus(ContractClaimStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ContractClaimStatus.IDLE), "move");
    }
}

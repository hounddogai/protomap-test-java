package com.acme.finance.revrec.contract.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractAdjustmentTest {
    @Test
    void startsInRequested() {
        ContractAdjustment item = ContractAdjustments.newContractAdjustment("code-808", "label-990");
        assertEquals(ContractAdjustmentStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        ContractAdjustment item = ContractAdjustments.newContractAdjustment("code-808", "label-990");
        try {
            item.moveTo(ContractAdjustmentStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ContractAdjustmentStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ContractAdjustment item = ContractAdjustments.newContractAdjustment("code-808", "label-990");
        item.setStatus(ContractAdjustmentStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ContractAdjustmentStatus.REQUESTED), "move");
    }
}

package com.acme.finance.revrec.contract.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractEstimateTest {
    @Test
    void startsInNew() {
        ContractEstimate item = ContractEstimates.newContractEstimate("code-785", "name-392");
        assertEquals(ContractEstimateStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        ContractEstimate item = ContractEstimates.newContractEstimate("code-785", "name-392");
        try {
            item.moveTo(ContractEstimateStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ContractEstimateStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ContractEstimate item = ContractEstimates.newContractEstimate("code-785", "name-392");
        item.setStatus(ContractEstimateStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ContractEstimateStatus.NEW), "move");
    }
}

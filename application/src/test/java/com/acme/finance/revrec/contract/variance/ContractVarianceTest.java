package com.acme.finance.revrec.contract.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractVarianceTest {
    @Test
    void startsInIdle() {
        ContractVariance item = ContractVariances.newContractVariance("code-229", "label-858");
        assertEquals(ContractVarianceStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        ContractVariance item = ContractVariances.newContractVariance("code-229", "label-858");
        try {
            item.moveTo(ContractVarianceStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ContractVarianceStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ContractVariance item = ContractVariances.newContractVariance("code-229", "label-858");
        item.setStatus(ContractVarianceStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ContractVarianceStatus.IDLE), "move");
    }
}

package com.acme.finance.revrec.contract.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractRollupTest {
    @Test
    void startsInDraft() {
        ContractRollup item = ContractRollups.newContractRollup("code-529", "title-148");
        assertEquals(ContractRollupStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        ContractRollup item = ContractRollups.newContractRollup("code-529", "title-148");
        try {
            item.moveTo(ContractRollupStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ContractRollupStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ContractRollup item = ContractRollups.newContractRollup("code-529", "title-148");
        item.setStatus(ContractRollupStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ContractRollupStatus.DRAFT), "move");
    }
}

package com.acme.finance.revrec.contract.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractScoreTest {
    @Test
    void startsInOpen() {
        ContractScore item = ContractScores.newContractScore("code-138", "name-452");
        assertEquals(ContractScoreStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        ContractScore item = ContractScores.newContractScore("code-138", "name-452");
        try {
            item.moveTo(ContractScoreStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ContractScoreStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ContractScore item = ContractScores.newContractScore("code-138", "name-452");
        item.setStatus(ContractScoreStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ContractScoreStatus.OPEN), "move");
    }
}

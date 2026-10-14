package com.acme.finance.revrec.contract.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractOverrideTest {
    @Test
    void startsInOpen() {
        ContractOverride item = ContractOverrides.newContractOverride("code-88", "name-976");
        assertEquals(ContractOverrideStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        ContractOverride item = ContractOverrides.newContractOverride("code-88", "name-976");
        try {
            item.moveTo(ContractOverrideStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ContractOverrideStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ContractOverride item = ContractOverrides.newContractOverride("code-88", "name-976");
        item.setStatus(ContractOverrideStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ContractOverrideStatus.OPEN), "move");
    }
}

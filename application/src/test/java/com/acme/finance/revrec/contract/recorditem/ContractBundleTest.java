package com.acme.finance.revrec.contract.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractBundleTest {
    @Test
    void startsInOpen() {
        ContractBundle item = ContractBundles.newContractBundle("code-470", "name-627");
        assertEquals(ContractBundleStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        ContractBundle item = ContractBundles.newContractBundle("code-470", "name-627");
        try {
            item.moveTo(ContractBundleStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ContractBundleStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ContractBundle item = ContractBundles.newContractBundle("code-470", "name-627");
        item.setStatus(ContractBundleStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ContractBundleStatus.OPEN), "move");
    }
}

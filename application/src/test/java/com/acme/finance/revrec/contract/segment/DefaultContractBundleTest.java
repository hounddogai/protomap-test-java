package com.acme.finance.revrec.contract.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultContractBundleTest {
    @Test
    void startsInProposed() {
        DefaultContractBundle item = DefaultContractBundles.newDefaultContractBundle("code-301", "name-719");
        assertEquals(DefaultContractBundleStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        DefaultContractBundle item = DefaultContractBundles.newDefaultContractBundle("code-301", "name-719");
        try {
            item.moveTo(DefaultContractBundleStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultContractBundleStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        DefaultContractBundle item = DefaultContractBundles.newDefaultContractBundle("code-301", "name-719");
        item.setStatus(DefaultContractBundleStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultContractBundleStatus.PROPOSED), "move");
    }
}

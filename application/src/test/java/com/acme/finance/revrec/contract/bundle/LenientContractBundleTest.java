package com.acme.finance.revrec.contract.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientContractBundleTest {
    @Test
    void startsInCreated() {
        LenientContractBundle item = LenientContractBundles.newLenientContractBundle("code-784", "label-594");
        assertEquals(LenientContractBundleStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        LenientContractBundle item = LenientContractBundles.newLenientContractBundle("code-784", "label-594");
        try {
            item.moveTo(LenientContractBundleStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientContractBundleStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        LenientContractBundle item = LenientContractBundles.newLenientContractBundle("code-784", "label-594");
        item.setStatus(LenientContractBundleStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientContractBundleStatus.CREATED), "move");
    }
}

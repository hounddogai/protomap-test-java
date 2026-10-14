package com.acme.finance.credit.covenant.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantBundleTest {
    @Test
    void startsInCreated() {
        CovenantBundle item = CovenantBundles.newCovenantBundle("code-879", "name-498");
        assertEquals(CovenantBundleStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        CovenantBundle item = CovenantBundles.newCovenantBundle("code-879", "name-498");
        try {
            item.moveTo(CovenantBundleStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CovenantBundleStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        CovenantBundle item = CovenantBundles.newCovenantBundle("code-879", "name-498");
        item.setStatus(CovenantBundleStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CovenantBundleStatus.CREATED), "move");
    }
}

package com.acme.finance.revrec.billing.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingCycleTest {
    @Test
    void startsInNew() {
        BillingCycle item = BillingCycles.newBillingCycle("code-656", "name-727");
        assertEquals(BillingCycleStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        BillingCycle item = BillingCycles.newBillingCycle("code-656", "name-727");
        try {
            item.moveTo(BillingCycleStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BillingCycleStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        BillingCycle item = BillingCycles.newBillingCycle("code-656", "name-727");
        item.setStatus(BillingCycleStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BillingCycleStatus.NEW), "move");
    }
}

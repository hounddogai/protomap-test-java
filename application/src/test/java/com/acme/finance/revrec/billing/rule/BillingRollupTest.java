package com.acme.finance.revrec.billing.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingRollupTest {
    @Test
    void startsInCreated() {
        BillingRollup item = BillingRollups.newBillingRollup("code-6", "name-907");
        assertEquals(BillingRollupStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        BillingRollup item = BillingRollups.newBillingRollup("code-6", "name-907");
        try {
            item.moveTo(BillingRollupStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BillingRollupStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        BillingRollup item = BillingRollups.newBillingRollup("code-6", "name-907");
        item.setStatus(BillingRollupStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BillingRollupStatus.CREATED), "move");
    }
}

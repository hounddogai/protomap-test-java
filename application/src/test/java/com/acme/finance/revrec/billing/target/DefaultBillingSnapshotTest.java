package com.acme.finance.revrec.billing.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultBillingSnapshotTest {
    @Test
    void startsInCreated() {
        DefaultBillingSnapshot item = DefaultBillingSnapshots.newDefaultBillingSnapshot("code-922", "name-683");
        assertEquals(DefaultBillingSnapshotStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        DefaultBillingSnapshot item = DefaultBillingSnapshots.newDefaultBillingSnapshot("code-922", "name-683");
        try {
            item.moveTo(DefaultBillingSnapshotStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultBillingSnapshotStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        DefaultBillingSnapshot item = DefaultBillingSnapshots.newDefaultBillingSnapshot("code-922", "name-683");
        item.setStatus(DefaultBillingSnapshotStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultBillingSnapshotStatus.CREATED), "move");
    }
}

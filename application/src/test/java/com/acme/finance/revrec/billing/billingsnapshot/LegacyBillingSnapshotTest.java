package com.acme.finance.revrec.billing.billingsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyBillingSnapshotTest {
    @Test
    void startsInCreated() {
        LegacyBillingSnapshot item = LegacyBillingSnapshots.newLegacyBillingSnapshot("code-720", "title-433");
        assertEquals(LegacyBillingSnapshotStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        LegacyBillingSnapshot item = LegacyBillingSnapshots.newLegacyBillingSnapshot("code-720", "title-433");
        try {
            item.moveTo(LegacyBillingSnapshotStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyBillingSnapshotStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        LegacyBillingSnapshot item = LegacyBillingSnapshots.newLegacyBillingSnapshot("code-720", "title-433");
        item.setStatus(LegacyBillingSnapshotStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyBillingSnapshotStatus.CREATED), "move");
    }
}

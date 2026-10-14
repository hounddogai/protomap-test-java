package com.acme.finance.spendctl.purchasecard.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardGroupTest {
    @Test
    void startsInCreated() {
        PurchaseCardGroup item = PurchaseCardGroups.newPurchaseCardGroup("code-268", "title-407");
        assertEquals(PurchaseCardGroupStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        PurchaseCardGroup item = PurchaseCardGroups.newPurchaseCardGroup("code-268", "title-407");
        try {
            item.moveTo(PurchaseCardGroupStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PurchaseCardGroupStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PurchaseCardGroup item = PurchaseCardGroups.newPurchaseCardGroup("code-268", "title-407");
        item.setStatus(PurchaseCardGroupStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PurchaseCardGroupStatus.CREATED), "move");
    }
}
